package p000X;

import android.content.Context;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gjl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35054Gjl implements InterfaceC182638if {
    public Context A00;
    public ThreadSummary A01;

    @Override // p000X.InterfaceC182638if
    public ImmutableList AnY() {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ThreadSummary threadSummary = this.A01;
        String string = threadSummary.Aqk().A0A;
        if (string != null && string.length() != 0) {
            builderA0x.add((Object) string);
        } else if (!ECF.A1b(threadSummary)) {
            string = this.A00.getString(2132021505);
            builderA0x.add((Object) string);
        }
        return C1C4.A01(builderA0x);
    }

    @Override // p000X.InterfaceC182638if
    public CharSequence Axk() {
        return null;
    }
}
