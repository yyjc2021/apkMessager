package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Matcher;

/* renamed from: X.Nzt */
/* loaded from: classes9.dex */
public final class C49816Nzt implements InterfaceC09600Lq {
    public Set A00;
    public Set A01;
    public boolean A02;

    @Override // p000X.InterfaceC09600Lq
    public ArrayList Aty() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new IntentFilter("com.google.android.gms.auth.api.phone.SMS_RETRIEVED"));
        return arrayListA0t;
    }

    @Override // p000X.InterfaceC09600Lq
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        Status status;
        Set<NFA> set;
        Set set2;
        if (!this.A02) {
            this.A00 = C272118f.A02(363);
            this.A01 = C272118f.A02(364);
            this.A02 = true;
        }
        Bundle extras = intent.getExtras();
        if (extras == null || (status = (Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS")) == null) {
            return;
        }
        AbstractC44812L6r.A1F(context);
        int i = status.A00;
        if (i != 0) {
            if (i != 15 || (set2 = this.A01) == null) {
                return;
            }
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                it.next();
            }
            return;
        }
        String str = (String) extras.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
        Set set3 = this.A01;
        if (set3 != null) {
            Iterator it2 = set3.iterator();
            while (it2.hasNext()) {
                it2.next();
            }
        }
        if (str == null || (set = this.A00) == null) {
            return;
        }
        for (NFA nfa : set) {
            Matcher matcher = NFA.A04.matcher(str);
            nfa.A02.post(new RunnableC50072OBk(nfa, matcher.find() ? matcher.group(1) : null));
        }
    }
}
