package p000X;

import android.content.DialogInterface;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.JYj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40929JYj {
    public final DialogInterface.OnClickListener A00;
    public final CharSequence A01;

    @NeverInline
    public C40929JYj(DialogInterface.OnClickListener onClickListener, CharSequence charSequence, Integer num) {
        C24750yX.A0G(num, 2);
        this.A01 = charSequence;
        this.A00 = onClickListener;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40929JYj) {
                C40929JYj c40929JYj = (C40929JYj) obj;
                if (!C24750yX.areEqual(this.A01, c40929JYj.A01) || !C24750yX.areEqual(this.A00, c40929JYj.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC36435HSq.A0C(C18N.A06(this.A01), -1085510111));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Button(label=");
        sbA0k.append((Object) this.A01);
        sbA0k.append(", style=");
        sbA0k.append(ServerW3CShippingAddressConstants.DEFAULT);
        AbstractC36440HSv.A1R(sbA0k, ", labelColorOverride=");
        sbA0k.append(", onClick=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
