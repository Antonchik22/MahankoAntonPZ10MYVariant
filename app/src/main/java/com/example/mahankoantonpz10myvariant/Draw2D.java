package com.example.mahankoantonpz10myvariant;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.Random;

public class Draw2D extends View {

    private final Paint mPaint = new Paint();
    private final Rect mRect = new Rect();
    private final Random mRandom = new Random();
    private final float[] mStarsX = new float[50];
    private final float[] mStarsY = new float[50];
    private final float[] mStarsSize = new float[50];
    private Bitmap mSpaceshipBitmap;

    public Draw2D(Context context) {
        super(context);
        initStars();
        initSpaceship();
    }

    public Draw2D(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        initStars();
        initSpaceship();
    }

    public Draw2D(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initStars();
        initSpaceship();
    }

    private void initStars() {
        for (int i = 0; i < 50; i++) {
            mStarsX[i] = mRandom.nextFloat();
            mStarsY[i] = mRandom.nextFloat();
            mStarsSize[i] = 0.5f + mRandom.nextFloat() * 2.5f;
        }
    }

    private void initSpaceship() {
        try {
            Resources res = getResources();
            Bitmap originalBitmap = BitmapFactory.decodeResource(res, R.drawable.spaceship);

            if (originalBitmap != null) {

                float scaleFactor = 0.33f;
                int newWidth = (int)(originalBitmap.getWidth() * scaleFactor);
                int newHeight = (int)(originalBitmap.getHeight() * scaleFactor);

                mSpaceshipBitmap = Bitmap.createScaledBitmap(originalBitmap,
                        newWidth, newHeight, true);

                originalBitmap.recycle();
            }
        } catch (Exception e) {
            mSpaceshipBitmap = null;
        }
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);

        int width = getWidth();
        int height = getHeight();

        mPaint.setStyle(Paint.Style.FILL);
        mPaint.setColor(Color.parseColor("#0A0A2A"));
        canvas.drawPaint(mPaint);

        mPaint.setColor(Color.WHITE);
        for (int i = 0; i < 50; i++) {
            float x = mStarsX[i] * width;
            float y = mStarsY[i] * height;
            float size = mStarsSize[i];
            canvas.drawCircle(x, y, size, mPaint);
        }

        mPaint.setColor(Color.parseColor("#FF8C00"));
        canvas.drawCircle(width - 120, 120, 80, mPaint);

        mPaint.setColor(Color.parseColor("#FF4500"));
        canvas.drawCircle(width - 140, 100, 15, mPaint);
        canvas.drawCircle(width - 90, 150, 10, mPaint);

        mPaint.setColor(Color.DKGRAY);
        canvas.drawRect(0, height - 120, width, height, mPaint);

        mPaint.setColor(Color.BLACK);
        canvas.drawRect(50, height - 110, width - 50, height - 40, mPaint);

        mPaint.setColor(Color.GREEN);
        mPaint.setTextSize(20);
        mPaint.setFakeBoldText(false);
        canvas.drawText("СИСТЕМЫ В НОРМЕ", 100, height - 80, mPaint);
        canvas.drawText("ОКИСЛЕНИЕ: 98%", 100, height - 55, mPaint);

        mPaint.setColor(Color.CYAN);
        mPaint.setTextSize(44);
        mPaint.setFakeBoldText(true);
        canvas.drawText("ОРБИТАЛЬНАЯ СТАНЦИЯ", 60, 80, mPaint);

        mPaint.setTextSize(36);
        canvas.drawText("«ГАЛАКТИКА-7»", 100, 120, mPaint);

        mPaint.setColor(Color.GRAY);
        canvas.drawRect(80, 150, 85, 250, mPaint);
        canvas.drawCircle(82, 145, 12, mPaint);

        canvas.drawRect(width - 85, 150, width - 80, 250, mPaint);
        canvas.drawCircle(width - 83, 145, 12, mPaint);

        mPaint.setColor(Color.LTGRAY);
        canvas.drawRect(width - 400, 300, width - 370, 305, mPaint);
        canvas.drawRect(width - 385, 295, width - 385, 310, mPaint);

        canvas.drawRect(width - 450, 350, width - 420, 355, mPaint);
        canvas.drawCircle(width - 435, 352, 8, mPaint);


        if (mSpaceshipBitmap != null) {

            int spaceshipX = width - mSpaceshipBitmap.getWidth() - 30;
            int spaceshipY = height - mSpaceshipBitmap.getHeight() - 30;
            canvas.drawBitmap(mSpaceshipBitmap, spaceshipX, spaceshipY, mPaint);

            mPaint.setColor(Color.YELLOW);
            mPaint.setTextSize(16);
            canvas.drawText("СТАРТ", spaceshipX, spaceshipY - 5, mPaint);
        }
        }
}

