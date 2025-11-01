package p000X;

import android.content.res.AssetManager;
import android.content.res.Resources;
import java.io.FileNotFoundException;
import kotlin.jvm.functions.Function0;

/* renamed from: X.HcE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36726HcE extends C0RQ implements Function0 {
    public static final C36726HcE A00 = new C36726HcE();

    public C36726HcE() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        try {
            AssetManager assets = ((Resources) C272118f.A01(65574)).getAssets();
            C24750yX.A0C(assets);
            return new LBU(assets);
        } catch (FileNotFoundException e) {
            AbstractC36971HgL.A00(null, "MsgBloksBundleConfigLoader", "Could not prepackaged config files", e);
            return null;
        }
    }
}
