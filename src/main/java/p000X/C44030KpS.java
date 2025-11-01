package p000X;

import android.view.View;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KpS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C44030KpS extends C0RQ implements Function2 {
    public static final C44030KpS A00 = new C44030KpS();

    public C44030KpS() {
        super(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005f  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        R7L r7l;
        String str;
        C37297Hmj c37297Hmj = (C37297Hmj) obj2;
        C24750yX.A0G(c37297Hmj, 1);
        if (c37297Hmj.A02) {
            r7l = c37297Hmj.A01;
            if (r7l == null) {
            }
        } else {
            R7L r7lA00 = AbstractC53628QTy.A00(AbstractC93734aB.A0B(c37297Hmj), new QHH(71000000L, 50000000L), "messenger_camera_preview");
            c37297Hmj.A01 = r7lA00;
            str = "liteCameraController";
            r7lA00.A08(76800);
            r7lA00.A07(0);
            ((C51678OxX) R7L.A00(r7lA00)).A0U = false;
            ((C51678OxX) R7L.A00(r7lA00)).A0R = false;
            c37297Hmj.A02 = true;
            R7L r7l2 = c37297Hmj.A01;
            if (r7l2 != null) {
                View viewA04 = r7l2.A04();
                c37297Hmj.A00 = viewA04;
                if (viewA04 != null) {
                    viewA04.setEnabled(false);
                    c37297Hmj.addView(viewA04);
                }
                r7l = c37297Hmj.A01;
                if (r7l == null) {
                    r7l.resume();
                    return new C2K7(new C187248rS(c37297Hmj, 2));
                }
                str = "liteCameraController";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
