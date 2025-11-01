package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.storagemanagement.mediamanager.model.MediaItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.E3x */
/* loaded from: classes6.dex */
public final class C29982E3x extends C0RQ implements Function2 {
    public final /* synthetic */ long $gridItemSpacing;
    public final /* synthetic */ C24774BlD this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29982E3x(C24774BlD c24774BlD, long j) {
        super(2);
        this.$gridItemSpacing = j;
        this.this$0 = c24774BlD;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C120955my c120955my = (C120955my) obj;
        MediaItem mediaItem = (MediaItem) obj2;
        boolean zA0Q = C24750yX.A0Q(0, c120955my, mediaItem);
        C29Y c29y = C29X.A02;
        C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A08, 0, this.$gridItemSpacing);
        C24774BlD c24774BlD = this.this$0;
        C41681s6 c41681s6 = c120955my.A00;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = c24774BlD.A01;
        MigColorScheme migColorScheme = c24774BlD.A04;
        E8B e8b = c24774BlD.A03;
        Integer num = c24774BlD.A05;
        List list = c24774BlD.A07;
        int iIndexOf = list.indexOf(mediaItem) + 1;
        boolean zContains = list.contains(mediaItem);
        boolean z = c24774BlD.A08;
        AbstractC165637oT.A11(zA0Q ? 1 : 0, fbUserSession, migColorScheme, e8b);
        C24750yX.A0G(num, 5);
        C25186Brr c25186Brr = new C25186Brr();
        c25186Brr.A02 = fbUserSession;
        c25186Brr.A05 = migColorScheme;
        c25186Brr.A04 = mediaItem;
        c25186Brr.A03 = e8b;
        c25186Brr.A06 = num;
        c25186Brr.A00 = iIndexOf;
        c25186Brr.A08 = zContains;
        c25186Brr.A01 = 0L;
        c25186Brr.A07 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC22354AkF.A0b(c25186Brr, c41681s6, c2h4A0V, c29xA0Q);
    }
}
