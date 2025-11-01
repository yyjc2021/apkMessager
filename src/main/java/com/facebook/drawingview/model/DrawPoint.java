package com.facebook.drawingview.model;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.io.Serializable;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.C51270Op4;

/* loaded from: classes8.dex */
public class DrawPoint implements Parcelable, Serializable {
    public static Path A00 = AbstractC36435HSq.A0W();
    public static final Parcelable.Creator CREATOR = new C51270Op4(71);
    public int mColour;
    public float mStrokeWidth;

    /* renamed from: mX */
    public float f3521mX;
    public PorterDuff.Mode mXfermode;

    /* renamed from: mY */
    public float f3522mY;

    public DrawPoint(Parcel parcel) {
        this.f3521mX = parcel.readFloat();
        this.f3522mY = parcel.readFloat();
        this.mStrokeWidth = parcel.readFloat();
        this.mColour = parcel.readInt();
        this.mXfermode = PorterDuff.Mode.valueOf(parcel.readString());
    }

    public void A00(Canvas canvas, Paint paint, View view) {
        DrawLine drawLine;
        if (!(this instanceof DrawLine)) {
            Path path = A00;
            path.reset();
            path.moveTo(this.f3521mX, this.f3522mY);
            path.lineTo(this.f3521mX + 0.5f, this.f3522mY);
            paint.setColor(this.mColour);
            paint.setStrokeWidth(this.mStrokeWidth);
            canvas.drawPath(path, paint);
            AbstractC36437HSs.A1E(paint, this.mXfermode);
            float f = this.f3521mX;
            float f2 = this.mStrokeWidth;
            float f3 = this.f3522mY;
            view.invalidate((int) (f - f2), (int) (f3 - f2), (int) (f + 0.5f + f2), (int) (f3 + f2));
            return;
        }
        DrawLine drawLine2 = (DrawLine) this;
        if (drawLine2 instanceof DrawQuad) {
            DrawQuad drawQuad = (DrawQuad) drawLine2;
            Path path2 = A00;
            path2.reset();
            path2.moveTo(drawQuad.mPreviousX, drawQuad.mPreviousY);
            path2.quadTo(drawQuad.mControlX, drawQuad.mControlY, drawQuad.f3521mX, drawQuad.f3522mY);
            paint.setColor(drawQuad.mColour);
            paint.setStrokeWidth(drawQuad.mStrokeWidth);
            AbstractC36437HSs.A1E(paint, drawQuad.mXfermode);
            canvas.drawPath(path2, paint);
            drawLine = drawQuad;
        } else {
            Path path3 = A00;
            path3.reset();
            path3.moveTo(drawLine2.mPreviousX, drawLine2.mPreviousY);
            path3.lineTo(drawLine2.f3521mX, drawLine2.f3522mY);
            paint.setColor(drawLine2.mColour);
            paint.setStrokeWidth(drawLine2.mStrokeWidth);
            AbstractC36437HSs.A1E(paint, drawLine2.mXfermode);
            canvas.drawPath(path3, paint);
            drawLine = drawLine2;
        }
        drawLine.A01(view);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.f3521mX);
        parcel.writeFloat(this.f3522mY);
        parcel.writeFloat(this.mStrokeWidth);
        parcel.writeInt(this.mColour);
        parcel.writeString(this.mXfermode.toString());
    }
}
