package p000X;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Spanned;
import com.google.common.base.Function;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

/* renamed from: X.RDy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract /* synthetic */ class AbstractC54616RDy implements Function {
    public static Object A00(Object obj) {
        C53730QZt c53730QZt = (C53730QZt) obj;
        Bundle bundleA0G = C18N.A0G();
        CharSequence charSequence = c53730QZt.A0G;
        if (charSequence != null) {
            bundleA0G.putCharSequence(C53730QZt.A0V, charSequence);
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                String str = AbstractC157717aV.A00;
                ArrayList<? extends Parcelable> arrayListA0t = AnonymousClass001.A0t();
                for (QWW qww : (QWW[]) spanned.getSpans(0, spanned.length(), QWW.class)) {
                    Bundle bundleA0G2 = C18N.A0G();
                    bundleA0G2.putString(QWW.A03, qww.A01);
                    bundleA0G2.putInt(QWW.A02, qww.A00);
                    arrayListA0t.add(AbstractC157717aV.A00(bundleA0G2, spanned, qww, 1));
                }
                for (C53684QWr c53684QWr : (C53684QWr[]) spanned.getSpans(0, spanned.length(), C53684QWr.class)) {
                    Bundle bundleA0G3 = C18N.A0G();
                    bundleA0G3.putInt(C53684QWr.A04, c53684QWr.A01);
                    bundleA0G3.putInt(C53684QWr.A03, c53684QWr.A00);
                    bundleA0G3.putInt(C53684QWr.A05, c53684QWr.A02);
                    arrayListA0t.add(AbstractC157717aV.A00(bundleA0G3, spanned, c53684QWr, 2));
                }
                for (C52901PvP c52901PvP : (C52901PvP[]) spanned.getSpans(0, spanned.length(), C52901PvP.class)) {
                    arrayListA0t.add(AbstractC157717aV.A00(null, spanned, c52901PvP, 3));
                }
                for (C53426QGv c53426QGv : (C53426QGv[]) spanned.getSpans(0, spanned.length(), C53426QGv.class)) {
                    Bundle bundleA0G4 = C18N.A0G();
                    bundleA0G4.putString(C53426QGv.A01, c53426QGv.A00);
                    arrayListA0t.add(AbstractC157717aV.A00(bundleA0G4, spanned, c53426QGv, 4));
                }
                if (!arrayListA0t.isEmpty()) {
                    bundleA0G.putParcelableArrayList(C53730QZt.A0M, arrayListA0t);
                }
            }
        }
        bundleA0G.putSerializable(C53730QZt.A0W, c53730QZt.A0F);
        bundleA0G.putSerializable(C53730QZt.A0Q, c53730QZt.A0E);
        bundleA0G.putFloat(C53730QZt.A0N, c53730QZt.A01);
        bundleA0G.putInt(C53730QZt.A0P, c53730QZt.A07);
        bundleA0G.putInt(C53730QZt.A0O, c53730QZt.A06);
        bundleA0G.putFloat(C53730QZt.A0R, c53730QZt.A02);
        bundleA0G.putInt(C53730QZt.A0S, c53730QZt.A08);
        bundleA0G.putInt(C53730QZt.A0Y, c53730QZt.A09);
        bundleA0G.putFloat(C53730QZt.A0X, c53730QZt.A05);
        bundleA0G.putFloat(C53730QZt.A0U, c53730QZt.A04);
        bundleA0G.putFloat(C53730QZt.A0K, c53730QZt.A00);
        bundleA0G.putBoolean(C53730QZt.A0b, c53730QZt.A0H);
        bundleA0G.putInt(C53730QZt.A0a, c53730QZt.A0B);
        bundleA0G.putInt(C53730QZt.A0Z, c53730QZt.A0A);
        bundleA0G.putFloat(C53730QZt.A0T, c53730QZt.A03);
        bundleA0G.putInt(C53730QZt.A0c, c53730QZt.A0C);
        Bitmap bitmap = c53730QZt.A0D;
        if (bitmap != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            AbstractC116205dI.A06(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
            bundleA0G.putByteArray(C53730QZt.A0J, byteArrayOutputStream.toByteArray());
        }
        return bundleA0G;
    }
}
