package p000X;

import com.facebook.android.instantexperiences.autofill.model.BrowserExtensionsAutofillData;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.N4n */
/* loaded from: classes9.dex */
public final class C48425N4n {
    public static HashSet A00(List list) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSetA0x.addAll(((BrowserExtensionsAutofillData) it.next()).A03().keySet());
        }
        return hashSetA0x;
    }
}
