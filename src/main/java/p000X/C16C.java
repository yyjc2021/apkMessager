package p000X;

import android.content.Context;
import android.os.Bundle;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.16C, reason: invalid class name */
/* loaded from: classes.dex */
public final class C16C implements InterfaceC264315c {
    public static final InterfaceC264315c A01;
    public static final InterfaceC264315c A02;
    public static final InterfaceC264315c A03;
    public Integer A00;

    static {
        Integer num = C0RG.A07;
        C16C c16c = new C16C();
        c16c.A00 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c16c;
        Integer num2 = C0RG.A01;
        C16C c16c2 = new C16C();
        c16c2.A00 = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c16c2;
        Integer num3 = C0RG.A0j;
        C16C c16c3 = new C16C();
        c16c3.A00 = num3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c16c3;
    }

    @Override // p000X.InterfaceC264315c
    public Bundle AP9(Context context, Bundle bundle) {
        C11T c11tA00 = AbstractC07930Cw.A00(context, ((C07890Cs) AbstractC07800Ch.A00).A02(), this.A00);
        final Bundle bundle2 = new Bundle();
        Iterator itA0z = AnonymousClass001.A0z(bundle);
        while (itA0z.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0z);
            try {
                C0Q7 c0q7 = (C0Q7) Enum.valueOf(C0Q7.class, strA0h);
                final C0Q8 c0q8 = c0q7.mWrapper;
                final String strName = c0q7.name();
                try {
                    c0q8.A04(new InterfaceC252510i() { // from class: X.15b
                        @Override // p000X.InterfaceC252510i
                        public final void onResult(Object obj) {
                            c0q8.A02(bundle2, obj, strName);
                        }
                    }, c11tA00, null, c0q7.mPrefKey);
                } catch (ClassCastException e) {
                    C18960nH.A0H("KeyValueWrapper", "preferencesToBundle got ClassCastException", e);
                }
            } catch (IllegalArgumentException e2) {
                C18960nH.A0K("PreferencesBasedStateHelper", "aidlBundleKey: %s not exist in FbnsAIDLConstants", e2, strA0h);
            }
        }
        return bundle2;
    }

    @Override // p000X.InterfaceC264315c
    public void APD(Context context, Bundle bundle) {
        C11S c11sAQE = AbstractC07930Cw.A00(context, ((C07890Cs) AbstractC07800Ch.A00).A02(), this.A00).AQE();
        Iterator itA0z = AnonymousClass001.A0z(bundle);
        while (itA0z.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0z);
            try {
                C0Q7 c0q7 = (C0Q7) Enum.valueOf(C0Q7.class, strA0h);
                c0q7.mWrapper.A01(bundle, c11sAQE, c0q7.name(), c0q7.mPrefKey);
            } catch (IllegalArgumentException e) {
                C18960nH.A0K("PreferencesBasedStateHelper", "aidlBundleKey: %s not exist in FbnsAIDLConstants", e, strA0h);
            }
        }
        c11sAQE.AGz();
    }
}
