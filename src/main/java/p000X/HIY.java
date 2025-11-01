package p000X;

import com.facebook.messaging.highlightstab.listener.impl.FriendsTabThreadKeyRepository;
import com.facebook.messaging.inbox.jewel.plugins.aggregatemessagerequest.clientnotificationgenerator.AggregateMessageRequestJewelGenerator;
import com.facebook.presence.note.msys.fetcher.MsysNotesFetcher;

/* loaded from: classes7.dex */
public final class HIY extends C0M7 {

    /* renamed from: $t */
    public final int f2075$t;
    public int A00;
    public long A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HIY(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f2075$t = i;
        this.A05 = obj;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof HIY) && ((HIY) obj).f2075$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f2075$t;
        this.A04 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                throw AnonymousClass001.A0R("getUserEbcStatus");
            case 1:
                return ((FriendsTabThreadKeyRepository) this.A05).A00(null, null, this);
            case 2:
                return ((AggregateMessageRequestJewelGenerator) this.A05).A00(null, this);
            default:
                return ((MsysNotesFetcher) this.A05).A07(this, 0L);
        }
    }
}
