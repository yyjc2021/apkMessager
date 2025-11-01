package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.EnumMap;
import java.util.Random;

/* loaded from: classes6.dex */
public final class C7B extends CZT {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public ThreadKey A03;
    public EnumMap A04;
    public boolean A05;

    public static final int A00(C7B c7b, EnumC25958CLe enumC25958CLe) {
        EnumMap enumMap = c7b.A04;
        Object objValueOf = enumMap.get(enumC25958CLe);
        if (objValueOf == null) {
            objValueOf = Integer.valueOf(new Random().nextInt());
            enumMap.put((EnumMap) enumC25958CLe, (EnumC25958CLe) objValueOf);
        }
        return AnonymousClass001.A01(objValueOf);
    }

    public static final void A01(C7B c7b, EnumC25958CLe enumC25958CLe, int i) {
        C273418w.A0C(c7b.A01).markerStart(i, A00(c7b, enumC25958CLe));
        C273418w.A0C(c7b.A01).markerAnnotate(i, A00(c7b, enumC25958CLe), "thread_type", c7b.A03.A06.toString());
        C273418w.A0C(c7b.A01).markerAnnotate(i, A00(c7b, enumC25958CLe), "tab_type", enumC25958CLe.name());
    }

    public static final void A02(C7B c7b, String str, String str2) {
        C273418w.A0G(c7b.A02);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_room_content_actions");
        if (c62112rgA0A.isSampled()) {
            AbstractC22352AkD.A1D(c62112rgA0A, str);
            AbstractC165637oT.A19(c62112rgA0A, c7b.A03);
            if (str2 != null) {
                AbstractC93734aB.A1M(c62112rgA0A, str2);
            }
            c62112rgA0A.Beo();
        }
    }
}
