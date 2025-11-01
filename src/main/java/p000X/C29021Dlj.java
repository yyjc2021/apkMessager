package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.peopletab.datasource.PeopleTabContactsDataSource$fetchPeopleTabContacts$1;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Dlj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29021Dlj extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1441$t = 1;
    public int A00;
    public int A01;
    public final long A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29021Dlj(C5L c5l, InterfaceC09350Kg interfaceC09350Kg, long j) {
        super(2, interfaceC09350Kg);
        this.A03 = c5l;
        this.A02 = j;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        if (this.f1441$t == 0) {
            return new C29021Dlj((C5L) this.A03, interfaceC09350Kg, this.A02);
        }
        return new C29021Dlj((C23139Axq) this.A03, interfaceC09350Kg, this.A00, this.A02);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29021Dlj) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay;
        int i;
        int iIntValue;
        InterfaceC17500kW c18a;
        Function2 c43332KdZ;
        Object value;
        BR9 br9;
        Object objA00 = obj;
        if (this.f1441$t != 0) {
            c0ay = C0AY.A02;
            int i2 = this.A01;
            i = 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    C0AX.A01(objA00);
                }
                C0AX.A01(objA00);
            } else {
                C0AX.A01(objA00);
                C23139Axq c23139Axq = (C23139Axq) this.A03;
                C0WC c0wc = c23139Axq.A0D;
                do {
                    value = c0wc.getValue();
                    br9 = (BR9) value;
                } while (!c0wc.AH4(value, BR9.A00(br9.A03, br9.A02, br9.A01, br9.A00, true)));
                MetaAiThreadSummaryRepository metaAiThreadSummaryRepository = (MetaAiThreadSummaryRepository) c23139Axq.A09.getValue();
                long j = this.A02;
                int i3 = this.A00;
                this.A01 = 1;
                objA00 = metaAiThreadSummaryRepository.A03(this, i3, j);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            }
            Object obj2 = this.A03;
            c18a = new C18A((InterfaceC17500kW) new C18B(new C22372AkY(obj2, null, 25), new AnonymousClass189(new C22372AkY(obj2, null, 24), objA00, 0)), 5);
            c43332KdZ = new C22556Anb(obj2, null, 30);
            this.A01 = i;
            if (C0B1.A00(this, c43332KdZ, c18a) == c0ay) {
                return c0ay;
            }
        } else {
            c0ay = C0AY.A02;
            int i4 = this.A01;
            i = 2;
            if (i4 != 0) {
                if (i4 == 1) {
                    iIntValue = this.A00;
                    C0AX.A01(objA00);
                }
                C0AX.A01(objA00);
            } else {
                C0AX.A01(objA00);
                C5L c5l = (C5L) this.A03;
                Map map = c5l.A0E;
                Number number = (Number) AbstractC12100Xa.A0Q(map.keySet());
                iIntValue = number != null ? number.intValue() + 1 : 0;
                map.put(AbstractC22352AkD.A0k(iIntValue), C17700kr.A00);
                C26964CmS c26964CmS = (C26964CmS) C273418w.A0D(((D96) c5l).A01);
                Context context = c5l.A06;
                FbUserSession fbUserSession = c5l.A08;
                CLL cll = c5l.A0C;
                int i5 = (int) this.A02;
                String str = c5l.A00;
                ImmutableList immutableListA0y = AbstractC93734aB.A0y("CREATION_TIME");
                this.A00 = iIntValue;
                this.A01 = 1;
                AbstractC165617oR.A19(c26964CmS.A00, cll, 2);
                objA00 = C0G6.A00(new PeopleTabContactsDataSource$fetchPeopleTabContacts$1(context, fbUserSession, cll, immutableListA0y, str, null, i5));
                if (objA00 == c0ay) {
                    return c0ay;
                }
            }
            c18a = (InterfaceC17500kW) objA00;
            c43332KdZ = new C43332KdZ(this.A03, null, iIntValue, 2);
            this.A01 = i;
            if (C0B1.A00(this, c43332KdZ, c18a) == c0ay) {
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29021Dlj(C23139Axq c23139Axq, InterfaceC09350Kg interfaceC09350Kg, int i, long j) {
        super(2, interfaceC09350Kg);
        this.A03 = c23139Axq;
        this.A02 = j;
        this.A00 = i;
    }
}
