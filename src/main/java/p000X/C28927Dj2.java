package p000X;

import android.net.Uri;
import android.view.View;
import com.facebook.messaging.groups.members.component.seeall.GroupMemberSeeAllRowItem;
import com.facebook.quicksilver.webviewservice.QuicksilverSandboxConsentBottomSheetActivity;
import dalvik.annotation.optimization.NeverInline;
import java.util.Locale;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Dj2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28927Dj2 implements C0RO, C08Q {

    /* renamed from: $t */
    public final int f1407$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C28927Dj2(Object obj, Object obj2, int i) {
        this.f1407$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        if (this.f1407$t != 0) {
            QuicksilverSandboxConsentBottomSheetActivity.A1E((View) this.A01, EnumC46568MFv.valueOf(((String) obj).toUpperCase(Locale.ROOT)), (QuicksilverSandboxConsentBottomSheetActivity) this.A00, AbstractC27657CzS.A01(String.valueOf(((Number) obj2).longValue())), (String) obj3, (String) obj4);
            return null;
        }
        int iA01 = AnonymousClass001.A01(obj2);
        InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj3;
        int iA012 = AnonymousClass001.A01(obj4);
        int iA03 = (iA012 & 6) == 0 ? iA012 | AbstractC22364AkP.A03(interfaceC10960Sg, obj) : iA012;
        if ((iA012 & 48) == 0) {
            iA03 |= AbstractC22364AkP.A02(interfaceC10960Sg, iA01);
        }
        if (interfaceC10960Sg.D7k(iA03 & 1, AbstractC93754aD.A1U(iA03 & 147, 146))) {
            GroupMemberSeeAllRowItem groupMemberSeeAllRowItem = (GroupMemberSeeAllRowItem) AbstractC22352AkD.A0o(this.A00, iA01);
            interfaceC10960Sg.DCf(-1423728933);
            Uri uri = groupMemberSeeAllRowItem.A00;
            String str = groupMemberSeeAllRowItem.A05;
            C56550SHh c56550SHh = new C56550SHh(str, uri);
            Object obj5 = this.A01;
            boolean zAEg = interfaceC10960Sg.AEg(obj5) | (interfaceC10960Sg.AEg(groupMemberSeeAllRowItem));
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (zAEg || objA0G == C10950Sf.A00) {
                objA0G = C29678DwX.A00(c11000Sk, obj5, groupMemberSeeAllRowItem, 38);
            }
            TNl.A02(interfaceC10960Sg, null, c56550SHh, str, null, (Function0) objA0G, 0, 60);
            interfaceC10960Sg.ARQ();
        } else {
            interfaceC10960Sg.DB8();
        }
        return C0Es.A00;
    }
}
