package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.EnumMap;
import java.util.Random;

/* loaded from: classes6.dex */
public final class C7A extends CZT {
    public Context A00;
    public C273418w A01;
    public ThreadKey A02;
    public EnumMap A03;
    public boolean A04;

    public static final int A00(C7A c7a, EnumC25958CLe enumC25958CLe) {
        EnumMap enumMap = c7a.A03;
        Object objValueOf = enumMap.get(enumC25958CLe);
        if (objValueOf == null) {
            objValueOf = Integer.valueOf(new Random().nextInt());
            enumMap.put((EnumMap) enumC25958CLe, (EnumC25958CLe) objValueOf);
        }
        return AnonymousClass001.A01(objValueOf);
    }

    public static final void A01(C7A c7a, EnumC25958CLe enumC25958CLe, int i) {
        C273418w.A0C(c7a.A01).markerStart(i, A00(c7a, enumC25958CLe));
        C273418w.A0C(c7a.A01).markerAnnotate(i, A00(c7a, enumC25958CLe), "thread_type", c7a.A02.A06.toString());
        C273418w.A0C(c7a.A01).markerAnnotate(i, A00(c7a, enumC25958CLe), "tab_type", enumC25958CLe.name());
    }
}
