package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.model.ChannelMember;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gwy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35649Gwy implements MailboxCallback {

    /* renamed from: $t */
    public final int f1967$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final boolean A03;

    public C35649Gwy(Object obj, Object obj2, String str, int i, boolean z) {
        this.f1967$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = str;
        this.A03 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        ChannelMember channelMember;
        int color;
        int i;
        switch (this.f1967$t) {
            case 0:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable != null) {
                    G5p g5p = (G5p) this.A01;
                    G7g g7g = (G7g) this.A00;
                    String str = this.A02;
                    boolean z = this.A03;
                    ECS ecs = (ECS) mailboxNullable.value;
                    if (ecs != null) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        int iA04 = C18N.A04(ecs);
                        for (int i2 = 0; i2 < iA04; i2++) {
                            String string = ecs.mResultSet.getString(i2, 0);
                            C24750yX.A0C(string);
                            boolean zA1O = AnonymousClass001.A1O(string.length());
                            String strA16 = AbstractC93734aB.A16(ecs, i2, 1);
                            C24750yX.A0C(strA16);
                            if (strA16.length() != 0) {
                                if (zA1O) {
                                    HashSet hashSetA0x = AnonymousClass001.A0x();
                                    String strA162 = AbstractC93734aB.A16(ecs, i2, 1);
                                    ECF.A1X(strA162);
                                    Member member = new Member(null, null, null, null, null, "", strA162, "", "", null, "", "", hashSetA0x, 0, 0L, 0L, 0L, 0L, AbstractC22361AkM.A1Y(ecs.mResultSet, i2, 15), false, false, false, false, false, false, false, false, false);
                                    String strA0r = AbstractC22357AkI.A0r(ecs, i2);
                                    C24750yX.A0C(strA0r);
                                    Boolean nullableBoolean = ecs.mResultSet.getNullableBoolean(i2, 6);
                                    boolean zBooleanValue = nullableBoolean != null ? nullableBoolean.booleanValue() : true;
                                    Boolean nullableBoolean2 = ecs.mResultSet.getNullableBoolean(i2, 7);
                                    channelMember = new ChannelMember(member, null, null, strA0r, false, zBooleanValue, nullableBoolean2 != null ? nullableBoolean2.booleanValue() : true, true);
                                } else {
                                    int iOrdinal = ((C2M8) C273418w.A0D(g5p.A04)).A00(ecs.mResultSet.getInteger(i2, 4)).ordinal();
                                    if (iOrdinal == 1 || iOrdinal == 13) {
                                        long jA09 = AbstractC93734aB.A09(ecs.mResultSet.getString(i2, 0));
                                        String strA163 = AbstractC93734aB.A16(ecs, i2, 1);
                                        C24750yX.A0C(strA163);
                                        String strA0r2 = AbstractC22357AkI.A0r(ecs, i2);
                                        C24750yX.A0C(strA0r2);
                                        String strA0o = AbstractC22357AkI.A0o(ecs, i2);
                                        C24750yX.A0C(strA0o);
                                        String strA0p = AbstractC22357AkI.A0p(ecs, i2);
                                        C31739Ere c31739Ere = new C31739Ere();
                                        c31739Ere.A02 = null;
                                        c31739Ere.A03 = null;
                                        c31739Ere.A00 = jA09;
                                        c31739Ere.A01 = null;
                                        c31739Ere.A09 = strA163;
                                        c31739Ere.A08 = strA0r2;
                                        c31739Ere.A07 = null;
                                        c31739Ere.A05 = strA0o;
                                        c31739Ere.A04 = null;
                                        c31739Ere.A06 = strA0p;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        channelMember = new ChannelMember(null, c31739Ere, null, "", true, false, false, false);
                                    } else {
                                        HashSet hashSetA0x2 = AnonymousClass001.A0x();
                                        long jA092 = AbstractC93734aB.A09(ecs.mResultSet.getString(i2, 0));
                                        String strA164 = AbstractC93734aB.A16(ecs, i2, 1);
                                        ECF.A1X(strA164);
                                        String strA0o2 = AbstractC22357AkI.A0o(ecs, i2);
                                        C2N6.A07(strA0o2, "profilePicUrl");
                                        Boolean nullableBoolean3 = ecs.mResultSet.getNullableBoolean(i2, 7);
                                        Member member2 = new Member(null, null, null, null, null, "", strA164, "", strA0o2, AbstractC22357AkI.A0w(ecs, i2), "", "", hashSetA0x2, 0, 0L, 0L, jA092, 0L, AbstractC22361AkM.A1Y(ecs.mResultSet, i2, 15), false, false, false, false, false, nullableBoolean3 != null ? nullableBoolean3.booleanValue() : true, false, false, false);
                                        String strA0r3 = AbstractC22357AkI.A0r(ecs, i2);
                                        C24750yX.A0C(strA0r3);
                                        Boolean nullableBoolean4 = ecs.mResultSet.getNullableBoolean(i2, 6);
                                        boolean zBooleanValue2 = nullableBoolean4 != null ? nullableBoolean4.booleanValue() : true;
                                        Boolean nullableBoolean5 = ecs.mResultSet.getNullableBoolean(i2, 7);
                                        channelMember = new ChannelMember(member2, null, Boolean.valueOf(AbstractC22361AkM.A1Y(ecs.mResultSet, i2, 14)), strA0r3, false, zBooleanValue2, nullableBoolean5 != null ? nullableBoolean5.booleanValue() : true, false);
                                    }
                                }
                                arrayListA0t.add(channelMember);
                            }
                        }
                        g7g.A00(str, arrayListA0t, z);
                        break;
                    }
                }
                break;
            case 1:
                EWI ewi = (EWI) this.A00;
                int size = ((List) this.A01).size();
                boolean z2 = this.A03;
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                String str2 = this.A02;
                Context context = ewi.getContext();
                if (context != null) {
                    if (zBooleanValue3) {
                        C126735xu c126735xu = (C126735xu) ewi.A0T.get();
                        FbUserSession fbUserSession = ewi.A01;
                        AnonymousClass066.A00(fbUserSession);
                        color = c126735xu.A01(context, fbUserSession, ewi.A0C);
                    } else {
                        color = context.getColor(C01872._name_removed__res_0x7f18025b);
                    }
                    LithoView lithoView = ewi.A05;
                    if (zBooleanValue3) {
                        i = R.plurals._name_removed__res_0x7f1200f7;
                        if (z2) {
                            i = R.plurals._name_removed__res_0x7f1200f5;
                        }
                    } else {
                        i = R.plurals._name_removed__res_0x7f1200f6;
                        if (z2) {
                            i = R.plurals._name_removed__res_0x7f1200f4;
                        }
                    }
                    EWI.A04(lithoView, ewi, AbstractC93744aC.A05(ewi).getQuantityString(i, size, Integer.valueOf(size), str2), color);
                    break;
                }
                break;
            default:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, AbstractC165617oR.A0R(), 0, 0, "MCAMailboxTamMessageDebug", "TamMessageDebugDetails", new C22420AlK(this, 98));
                break;
        }
    }
}
