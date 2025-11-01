package p000X;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.Hdx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36828Hdx {
    public int A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public final Typeface A04;
    public final List A05;
    public final List A06;
    public final Typeface.Builder A07;

    public C36828Hdx(AssetManager assetManager, String str, List list) {
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(assetManager, str);
        C24750yX.A0C(typefaceCreateFromAsset);
        this.A04 = typefaceCreateFromAsset;
        this.A00 = 400;
        this.A07 = new Typeface.Builder(assetManager, str);
        this.A06 = list == null ? C17700kr.A00 : list;
        this.A05 = new ArrayList();
        this.A01 = "";
    }

    public static final Typeface A00(C36828Hdx c36828Hdx) {
        if (!c36828Hdx.A02 && c36828Hdx.A05.isEmpty()) {
            return AbstractC51271Op5.A03(c36828Hdx.A04, c36828Hdx.A00, c36828Hdx.A03);
        }
        if (c36828Hdx.A02) {
            c36828Hdx.A07.setFontVariationSettings(c36828Hdx.A01);
        } else {
            List list = c36828Hdx.A05;
            if (!list.isEmpty()) {
                c36828Hdx.A07.setFontVariationSettings((FontVariationAxis[]) list.toArray(new FontVariationAxis[0]));
            }
        }
        return c36828Hdx.A07.build();
    }
}
