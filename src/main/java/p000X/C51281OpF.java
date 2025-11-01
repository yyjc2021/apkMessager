package p000X;

import android.content.res.AssetManager;
import com.facebook.hyperthrift.HyperThriftBase;
import com.facebook.hyperthrift.reflect.GeneratedHyperThriftClassLookup;

/* renamed from: X.OpF */
/* loaded from: classes10.dex */
public final class C51281OpF {
    public final C51280OpE A00;
    public final GeneratedHyperThriftClassLookup A01;

    public C51281OpF(AssetManager assetManager) {
        C51287OpU c51287OpU = new C51287OpU(assetManager);
        GeneratedHyperThriftClassLookup generatedHyperThriftClassLookup = new GeneratedHyperThriftClassLookup();
        this.A00 = new C51280OpE(c51287OpU);
        this.A01 = generatedHyperThriftClassLookup;
    }

    public HyperThriftBase A00(AbstractC30253EFc abstractC30253EFc, String str) {
        return C56338S1i.A00(new C56338S1i(this.A00, this.A01, abstractC30253EFc), str);
    }
}
