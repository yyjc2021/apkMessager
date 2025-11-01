package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.messaging.model.messages.Message;
import com.google.common.collect.ImmutableList;
import java.util.Set;

/* renamed from: X.6V7, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6V7 implements InterfaceC162577ix {
    public final InterfaceC164967n3 A00;
    public final Set A01 = new C0SN(0);

    public C6V7(InterfaceC164967n3 interfaceC164967n3) {
        this.A00 = interfaceC164967n3;
    }

    @Override // p000X.InterfaceC162577ix
    public C207629tF BOJ(Message message) {
        if (message != null) {
            ImmutableList.Builder builder = ImmutableList.builder();
            ViewGroup viewGroupAzX = this.A00.AzX();
            if (viewGroupAzX != null) {
                int childCount = viewGroupAzX.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroupAzX.getChildAt(i);
                    if (childAt instanceof C207629tF) {
                        builder.add((Object) childAt);
                    }
                }
                builder.addAll(this.A01);
            }
            C4GG c4ggA0e = C18N.A0e(C1C4.A01(builder));
            while (c4ggA0e.hasNext()) {
                C207629tF c207629tF = (C207629tF) c4ggA0e.next();
                InterfaceC22329Ajq interfaceC22329Ajq = c207629tF.A03;
                if (interfaceC22329Ajq == null) {
                    throw AnonymousClass001.A0O();
                }
                Message messageB38 = interfaceC22329Ajq.B38();
                if (messageB38 != null && C24750yX.areEqual(message.A1q, messageB38.A1q)) {
                    return c207629tF;
                }
            }
        }
        return null;
    }
}
