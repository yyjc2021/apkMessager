package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;

/* renamed from: X.1nB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39251nB {
    public ArrayList A00;
    public final C39251nB A01;
    public final Class A02;

    public C39251nB(C39251nB c39251nB, Class cls) {
        this.A01 = c39251nB;
        this.A02 = cls;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[ClassStack (self-refs: ");
        ArrayList arrayList = this.A00;
        sbA0k.append(arrayList == null ? ConstantsKt.CAMERA_ID_FRONT : String.valueOf(arrayList.size()));
        sbA0k.append(')');
        C39251nB c39251nB = this;
        do {
            sbA0k.append(' ');
            sbA0k.append(c39251nB.A02.getName());
            c39251nB = c39251nB.A01;
        } while (c39251nB != null);
        return C18P.A0p(sbA0k);
    }
}
