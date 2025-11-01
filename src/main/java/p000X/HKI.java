package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.push.constants.PushProperty;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class HKI extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2093$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final String A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HKI(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, String str, int i, int i2) {
        super(1);
        this.f2093$t = i2;
        this.A07 = obj;
        this.A05 = obj2;
        this.A04 = obj3;
        this.A00 = i;
        this.A08 = str;
        this.A06 = obj4;
        this.A03 = obj5;
        this.A02 = obj6;
        this.A01 = obj7;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Resources.NotFoundException {
        if (this.f2093$t != 0) {
            Bitmap bitmap = (Bitmap) obj;
            F08 f08 = (F08) this.A07;
            GRf gRf = (GRf) C273418w.A0D(f08.A02);
            FbUserSession fbUserSession = (FbUserSession) this.A05;
            Context context = (Context) this.A04;
            int i = this.A00;
            String str = this.A08;
            CommunityMessagingNotification communityMessagingNotification = (CommunityMessagingNotification) this.A06;
            gRf.A05(context, bitmap, fbUserSession, communityMessagingNotification, str, new HKI(f08, bitmap, fbUserSession, communityMessagingNotification, this.A03, this.A02, this.A01, str, i, 0), i);
        } else {
            C1518078k c1518078k = (C1518078k) obj;
            C24750yX.A0G(c1518078k, 0);
            F08 f082 = (F08) this.A07;
            Object obj2 = this.A04;
            CommunityMessagingNotification communityMessagingNotification2 = (CommunityMessagingNotification) this.A06;
            int i2 = this.A00;
            String str2 = this.A08;
            Intent intent = (Intent) this.A03;
            Bundle bundle = (Bundle) this.A02;
            List list = (List) this.A01;
            Bitmap bitmap2 = (Bitmap) this.A05;
            C24750yX.A0G(obj2, 0);
            AbstractC22361AkM.A0y(2, communityMessagingNotification2, str2, intent);
            c1518078k.A0D(bitmap2);
            Bundle bundleA0G = C18N.A0G();
            if (bundle != null) {
                bundleA0G.putAll(bundle);
            }
            bundleA0G.putBoolean("isCommunity", true);
            String str3 = communityMessagingNotification2.A04;
            if (str3 != null && str3.length() != 0) {
                bundleA0G.putCharSequence("msgId", str3);
            }
            bundleA0G.putCharSequence("threadKeyString", AbstractC93754aD.A0s(communityMessagingNotification2.A04()));
            String strA00 = AbstractC76793hO.A00(154);
            PushProperty pushProperty = ((MessagingNotification) communityMessagingNotification2).A03;
            bundleA0G.putString(strA00, pushProperty == null ? null : pushProperty.A0C);
            bundleA0G.putSerializable(AbstractC76793hO.A00(153), communityMessagingNotification2.A03());
            c1518078k.A0D = bundleA0G;
            C0M4 c0m4 = ((GBE) f082).A02.A00;
            c1518078k.A0A(((C126775xz) c0m4.get()).A0B(intent, communityMessagingNotification2, str2, i2));
            c1518078k.A0B(((C126775xz) c0m4.get()).A0D(communityMessagingNotification2, str2, i2));
            c1518078k.A03 = 1;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    c1518078k.A0G((C125735vu) it.next());
                }
            }
            ECI.A1D(c1518078k, ECH.A0P(f082.A01), communityMessagingNotification2, str2, i2);
        }
        return C0Es.A00;
    }
}
