package p000X;

import android.text.TextUtils;
import com.facebook.messaging.composer.quickreply.logging.type.QuickReplyLoggingType;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.957, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass957 extends C99J implements InterfaceC22329Ajq {
    public ThreadKey A00;
    public final QuickReplyLoggingType A01;
    public final EnumC181448gJ A02 = EnumC181448gJ.A0B;
    public final ImmutableList A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final boolean A07;
    public final boolean A08;

    @NeverInline
    public AnonymousClass957(QuickReplyLoggingType quickReplyLoggingType, ThreadKey threadKey, ImmutableList immutableList, String str, String str2, String str3, boolean z, boolean z2) {
        this.A00 = threadKey;
        this.A06 = str;
        this.A04 = str2;
        this.A03 = immutableList;
        this.A07 = z;
        this.A01 = quickReplyLoggingType;
        this.A08 = z2;
        this.A05 = str3;
    }

    @Override // p000X.InterfaceC22030AeS
    public long Auf() {
        return Long.MIN_VALUE;
    }

    @Override // p000X.InterfaceC22329Ajq
    public EnumC181448gJ BBO() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bar(InterfaceC22329Ajq interfaceC22329Ajq) {
        if (interfaceC22329Ajq.getClass() != AnonymousClass957.class) {
            return false;
        }
        return TextUtils.equals(this.A06, ((AnonymousClass957) interfaceC22329Ajq).A06);
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bat(InterfaceC22329Ajq interfaceC22329Ajq) {
        return this.A02 == interfaceC22329Ajq.BBO();
    }

    public String toString() {
        return "RowIceBreakerItem";
    }
}
