package p000X;

import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.StoryReplyMessageSendBinder;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.XmaReplyMessageSender;

/* loaded from: classes7.dex */
public final class HIV extends C0M7 {

    /* renamed from: $t */
    public final int f2074$t;
    public int A00;
    public long A01;
    public long A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public Object A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;
    public final Object A0D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HIV(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f2074$t = i;
        this.A0D = obj;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f2074$t;
        this.A0C = obj;
        this.A00 |= Integer.MIN_VALUE;
        return i != 0 ? ((XmaReplyMessageSender) this.A0D).A02(null, null, null, null, null, null, null, this, 0L, 0L) : ((StoryReplyMessageSendBinder) this.A0D).A00(null, null, null, null, null, null, this, 0L, 0L);
    }
}
