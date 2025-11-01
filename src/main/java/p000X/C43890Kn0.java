package p000X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Kn0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43890Kn0 extends C0RQ implements Function1 {
    public static final C43890Kn0 A00 = new C43890Kn0();

    public C43890Kn0() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ImagineGeneratedMedia imagineGeneratedMedia;
        C41754Jmz c41754Jmz = (C41754Jmz) obj;
        C24750yX.A0G(c41754Jmz, 0);
        boolean z = false;
        if (c41754Jmz.A02 == C0RG.A01 && ((imagineGeneratedMedia = c41754Jmz.A01) == null || !C18O.A1Y(imagineGeneratedMedia.A05, false))) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
