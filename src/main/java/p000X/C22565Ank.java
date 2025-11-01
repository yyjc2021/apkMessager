package p000X;

import android.content.Context;
import android.net.Uri;
import androidx.compose.p002ui.platform.AndroidComposeView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.presence.api.model.LightweightInteractions;
import com.facebook.presence.api.model.Note;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Ank, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22565Ank extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f971$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22565Ank(int i, int i2, Object obj, Object obj2, Object obj3, Object obj4) {
        super(1);
        this.f971$t = i2;
        this.A01 = obj;
        this.A04 = obj2;
        this.A02 = obj3;
        this.A00 = i;
        this.A03 = obj4;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        E72 e72;
        boolean zA00;
        C25072Bq1 c25072Bq1;
        Note note;
        Object objA0o;
        switch (this.f971$t) {
            case 0:
                e72 = (E72) obj;
                Object obj2 = this.A01;
                C56410S5e c56410S5e = (C56410S5e) this.A04;
                if (obj2 == ((C58647TaK) ((AndroidComposeView) TVU.A05(c56410S5e)).A0a).A04) {
                    zA00 = TU2.A00(c56410S5e, (C56410S5e) this.A02, (Function1) this.A03, this.A00);
                    Boolean boolValueOf = Boolean.valueOf(zA00);
                    if (zA00 && e72.Ar3()) {
                        return null;
                    }
                    return boolValueOf;
                }
                return AnonymousClass001.A0K();
            case 1:
                e72 = (E72) obj;
                Object obj3 = this.A01;
                C56410S5e c56410S5e2 = (C56410S5e) this.A04;
                if (obj3 == ((C58647TaK) ((AndroidComposeView) TVU.A05(c56410S5e2)).A0a).A04) {
                    zA00 = TVy.A04(c56410S5e2, (TNO) this.A02, (Function1) this.A03, this.A00);
                    Boolean boolValueOf2 = Boolean.valueOf(zA00);
                    if (zA00) {
                        break;
                    }
                    return boolValueOf2;
                }
                return AnonymousClass001.A0K();
            case 2:
                ImmutableList immutableList = (ImmutableList) obj;
                C24750yX.A0G(immutableList, 0);
                if (immutableList.size() <= 0) {
                    throw AnonymousClass001.A0P("invalid user list");
                }
                ECS ecs = (ECS) this.A01;
                int i = this.A00;
                C4KG c4kg = (C4KG) this.A02;
                User user = (User) AbstractC93744aC.A0g(immutableList, 0);
                ThreadKey threadKey = (ThreadKey) this.A03;
                Long nullableLong = ecs.mResultSet.getNullableLong(i, 9);
                if (nullableLong == null) {
                    throw AnonymousClass001.A0O();
                }
                long jLongValue = nullableLong.longValue();
                C5QF c5qf = new C5QF();
                c5qf.A0D(AbstractC22357AkI.A0o(ecs, i));
                c5qf.A1q = AbstractC22357AkI.A0q(ecs, i);
                C79113lz c79113lz = new C79113lz();
                c79113lz.A0A = user.A0n;
                c79113lz.A0E = user.A0a.displayName;
                c79113lz.A01(Long.valueOf(user.A0N));
                c79113lz.A02(Long.valueOf(user.A0O));
                c79113lz.A07 = jLongValue;
                c5qf.A0L = c79113lz.A00();
                c5qf.A0A(new SecretString(c4kg.A08));
                c5qf.A0V = threadKey;
                c5qf.A05 = ecs.mResultSet.getLong(i, 8);
                C4QI c4qi = c4kg.A03;
                c5qf.A0C = AnonymousClass462.A00(c4qi != null ? c4qi.A04 : null);
                c5qf.A1p = c4kg.A09;
                return AbstractC93734aB.A0g(c5qf);
            case 3:
                List<Uri> listA0x = AbstractC22355AkG.A0x(obj);
                C123085qr c123085qr = (C123085qr) C273318u.A05((Context) this.A01, 99702);
                int size = listA0x.size();
                C51642Ql c51642Ql = (C51642Ql) this.A04;
                C2A4 c2a4A00 = C51642Ql.A00(c51642Ql);
                Integer num = (Integer) this.A02;
                c2a4A00.A0d(num, Integer.valueOf(size), "media_attachment_queried_count");
                C51642Ql.A00(c51642Ql).A0d(num, Boolean.valueOf(AnonymousClass001.A1P(size, this.A00)), "media_limit_reach");
                if (size == 0) {
                    C2A4.A00(C51642Ql.A00(c51642Ql), num, "end_as_zero_media_attachment_queried_count", (short) 4);
                }
                C2A4 c2a4A002 = C51642Ql.A00(c51642Ql);
                FbUserSession fbUserSession = c51642Ql.A00;
                c2a4A002.A0e(num, "unread_image_uri_fetch_request_start");
                Number number = (Number) this.A03;
                C123105qt c123105qt = new C123105qt(Integer.valueOf(listA0x.size()), num, number != null ? number.longValue() : C273418w.A00(c51642Ql.A02));
                int i2 = 0;
                int i3 = 0;
                for (Uri uri : listA0x) {
                    C51642Ql.A00(c51642Ql).A0e(num, AbstractC10760Rg.A0V("unread_image_uri_fetch_request_uri_", i2));
                    if (c123085qr.A0C(fbUserSession, CallerContext.A0B("MediaMessagePrefetcher"), c123105qt, C0RG.A0u, Integer.valueOf(i2), C24750yX.A07(uri), C66I.A01(uri), C18P.A1Z(c51642Ql.A07))) {
                        i3++;
                    }
                    i2++;
                    if (i2 == size) {
                        C51642Ql.A00(c51642Ql).A0d(num, Integer.valueOf(i3), "media_attachment_fetch_count");
                        C2A4.A00(C51642Ql.A00(c51642Ql), num, "end_as_image_uri_fetch_request_sent_end", (short) 2);
                    }
                }
                return C0Es.A00;
            case 4:
                C25072Bq1 c25072Bq12 = (C25072Bq1) this.A04;
                Function1 function1 = c25072Bq12.A06;
                User user2 = ((LightweightInteractions) this.A01).A00;
                function1.invoke(user2);
                Note note2 = c25072Bq12.A03;
                if (note2 != null) {
                    CXy cXy = (CXy) this.A02;
                    BS3 bs3 = c25072Bq12.A04;
                    EnumC131656Hr enumC131656Hr = bs3.A02;
                    EnumC56827SXp enumC56827SXp = bs3.A03;
                    boolean z = bs3.A0A;
                    long j = note2.A05;
                    long jA0B = AbstractC22358AkJ.A0B(user2);
                    long j2 = note2.A07;
                    EnumC51172Oe enumC51172OeBJY = ((C4Lg) this.A03).BJY();
                    C24750yX.A0C(enumC51172OeBJY);
                    cXy.A01(enumC131656Hr, enumC56827SXp, C25072Bq1.A05(enumC51172OeBJY), this.A00, j, jA0B, j2, z, bs3.A09);
                }
                return C0Es.A00;
            case 5:
                c25072Bq1 = (C25072Bq1) this.A04;
                note = c25072Bq1.A03;
                if (note != null) {
                    objA0o = this.A02;
                    CXy cXy2 = (CXy) objA0o;
                    BS3 bs32 = c25072Bq1.A04;
                    EnumC131656Hr enumC131656Hr2 = bs32.A02;
                    EnumC56827SXp enumC56827SXp2 = bs32.A03;
                    boolean z2 = bs32.A0A;
                    long j3 = note.A05;
                    long jA0B2 = AbstractC22358AkJ.A0B(((LightweightInteractions) this.A01).A00);
                    long j4 = note.A07;
                    EnumC51172Oe enumC51172OeBJY2 = ((C4Lg) this.A03).BJY();
                    C24750yX.A0C(enumC51172OeBJY2);
                    EnumC53342Zk enumC53342ZkA05 = C25072Bq1.A05(enumC51172OeBJY2);
                    boolean z3 = bs32.A09;
                    int i4 = this.A00;
                    C24750yX.A0G(enumC131656Hr2, 0);
                    ((C81433qH) C273418w.A0D(cXy2.A00)).A0D(null, enumC131656Hr2, AbstractC22354AkF.A05(z2 ? 1 : 0), C2KO.A01, enumC56827SXp2, ((C81433qH) C273418w.A0D(cXy2.A00)).A07(enumC53342ZkA05, false), C2KS.A12, C2KL.ONE_PX_IMPRESSION, i4, j3, jA0B2, j4, z3);
                }
                return C0Es.A00;
            case 6:
                C25072Bq1 c25072Bq13 = (C25072Bq1) this.A04;
                Function1 function12 = c25072Bq13.A07;
                User user3 = ((LightweightInteractions) this.A01).A00;
                function12.invoke(user3);
                Note note3 = c25072Bq13.A03;
                if (note3 != null) {
                    CXy cXy3 = (CXy) this.A02;
                    BS3 bs33 = c25072Bq13.A04;
                    EnumC131656Hr enumC131656Hr3 = bs33.A02;
                    EnumC56827SXp enumC56827SXp3 = bs33.A03;
                    boolean z4 = bs33.A0A;
                    long j5 = note3.A05;
                    long jA0B3 = AbstractC22358AkJ.A0B(user3);
                    long j6 = note3.A07;
                    EnumC51172Oe enumC51172OeBJY3 = ((C4Lg) this.A03).BJY();
                    C24750yX.A0C(enumC51172OeBJY3);
                    cXy3.A00(enumC131656Hr3, enumC56827SXp3, C25072Bq1.A05(enumC51172OeBJY3), this.A00, j5, jA0B3, j6, z4, bs33.A09);
                }
                return C0Es.A00;
            case 7:
                c25072Bq1 = (C25072Bq1) this.A04;
                note = c25072Bq1.A03;
                if (note != null) {
                    objA0o = AbstractC165617oR.A0o(this.A02);
                    CXy cXy22 = (CXy) objA0o;
                    BS3 bs322 = c25072Bq1.A04;
                    EnumC131656Hr enumC131656Hr22 = bs322.A02;
                    EnumC56827SXp enumC56827SXp22 = bs322.A03;
                    boolean z22 = bs322.A0A;
                    long j32 = note.A05;
                    long jA0B22 = AbstractC22358AkJ.A0B(((LightweightInteractions) this.A01).A00);
                    long j42 = note.A07;
                    EnumC51172Oe enumC51172OeBJY22 = ((C4Lg) this.A03).BJY();
                    C24750yX.A0C(enumC51172OeBJY22);
                    EnumC53342Zk enumC53342ZkA052 = C25072Bq1.A05(enumC51172OeBJY22);
                    boolean z32 = bs322.A09;
                    int i42 = this.A00;
                    C24750yX.A0G(enumC131656Hr22, 0);
                    ((C81433qH) C273418w.A0D(cXy22.A00)).A0D(null, enumC131656Hr22, AbstractC22354AkF.A05(z22 ? 1 : 0), C2KO.A01, enumC56827SXp22, ((C81433qH) C273418w.A0D(cXy22.A00)).A07(enumC53342ZkA052, false), C2KS.A12, C2KL.ONE_PX_IMPRESSION, i42, j32, jA0B22, j42, z32);
                }
                return C0Es.A00;
            default:
                C9OQ.A05(((C4b5) obj).A00(), (C130906Du) this.A01, (C113955Wf) this.A03, (C9OQ) this.A04, Integer.valueOf(this.A00));
                return C0Es.A00;
        }
    }
}
