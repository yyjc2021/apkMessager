package com.facebook.contacts.upload.messenger;

import com.facebook.phonenumbers.PhoneNumberUtil;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collection;
import java.util.List;
import p000X.C18O;
import p000X.C272118f;
import p000X.C47683MmT;
import p000X.C48190Mvc;
import p000X.C4GG;
import p000X.ECH;
import p000X.InterfaceC17960lN;
import p000X.TDE;

/* loaded from: classes9.dex */
public final class MessengerContactUploadHelper {
    public final InterfaceC17960lN A00;
    public final PhoneNumberUtil A01;

    public MessengerContactUploadHelper() {
        InterfaceC17960lN interfaceC17960lNA09 = ECH.A09();
        PhoneNumberUtil phoneNumberUtil = (PhoneNumberUtil) C272118f.A01(131168);
        this.A00 = interfaceC17960lNA09;
        this.A01 = phoneNumberUtil;
    }

    public static ImmutableList A00(ImmutableList immutableList) {
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            TDE tde = (TDE) it.next();
            int iIntValue = tde.A02.intValue();
            if (iIntValue == 0 || iIntValue == 1 || iIntValue == 3) {
                int iIntValue2 = tde.A01.intValue();
                if (iIntValue2 == 0 || iIntValue2 == 1) {
                    builder.add((Object) tde);
                } else {
                    tde.toString();
                }
            }
        }
        return builder.build();
    }

    public static ImmutableMap A01(ImmutableList immutableList) {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        if (immutableList != null) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                C48190Mvc c48190Mvc = (C48190Mvc) it.next();
                ImmutableList.Builder builder = ImmutableList.builder();
                List list = c48190Mvc.A08;
                if (list != null) {
                    C4GG it2 = ImmutableList.copyOf((Collection) list).iterator();
                    while (it2.hasNext()) {
                        builder.add((Object) ((C47683MmT) it2.next()).A00);
                    }
                }
                builderA0O.put(c48190Mvc.A06, builder.build());
            }
        }
        return builderA0O.build();
    }
}
