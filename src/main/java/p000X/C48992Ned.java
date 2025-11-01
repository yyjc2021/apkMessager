package p000X;

import com.facebook.android.instantexperiences.autofill.model.AddressAutofillData;
import com.facebook.android.instantexperiences.autofill.model.NameAutofillData;
import com.facebook.android.instantexperiences.autofill.model.TelephoneAutofillData;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.Ned, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48992Ned implements OT1 {
    public final /* synthetic */ SettableFuture A00;
    public final /* synthetic */ String A01;

    public C48992Ned(SettableFuture settableFuture, String str) {
        this.A01 = str;
        this.A00 = settableFuture;
    }

    @Override // p000X.OT1
    public void BqY(List list, List list2, List list3, List list4) {
        C24750yX.A0G(list, 0);
        C18Q.A0W(list2, list3, list4);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String str = this.A01;
        if (AbstractC12100Xa.A15(NameAutofillData.A00, str)) {
            arrayListA0t.addAll(list);
        } else if (AbstractC12100Xa.A15(TelephoneAutofillData.A01, str)) {
            arrayListA0t.addAll(list2);
        } else if (AddressAutofillData.A00.contains(str)) {
            arrayListA0t.addAll(list3);
        } else {
            arrayListA0t.addAll(list4);
        }
        this.A00.set(arrayListA0t);
    }
}
