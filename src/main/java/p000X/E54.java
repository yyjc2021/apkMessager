package p000X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.xapp.messaging.composer.emoji.event.EmojiTabDataRenderedEvent;

/* loaded from: classes6.dex */
public final class E54 extends C0RQ implements C08R {

    /* renamed from: $t */
    public final int f1593$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E54(Object obj, int i) {
        super(5);
        this.f1593$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c0  */
    @Override // p000X.C08R
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        C45251ym c45251ym;
        C08Q c08q;
        Object obj6;
        BSb bSb;
        Integer numA10;
        switch (this.f1593$t) {
            case 0:
                long jA07 = AnonymousClass001.A07(obj3);
                int iA01 = AnonymousClass001.A01(obj4);
                int iA012 = AnonymousClass001.A01(obj5);
                C08R c08r = ((C38595IRm) this.A00).A0C;
                if (c08r != null) {
                    c08r.invoke(obj, obj2, Long.valueOf(jA07), Integer.valueOf(iA01), Integer.valueOf(iA012));
                    break;
                }
                break;
            case 1:
                AbstractC22361AkM.A1P(obj3, obj4, obj5);
                C25129Bqw c25129Bqw = (C25129Bqw) this.A00;
                C120855mo c120855mo = c25129Bqw.A06;
                C873844v c873844v = c120855mo.A00;
                if (c873844v != null && (c45251ym = c873844v.A01) != null && c45251ym.A0E && !c25129Bqw.A04.A01) {
                    c873844v.A03();
                    if (!C25129Bqw.A05(c25129Bqw)) {
                        c120855mo.A02(C0RG.A00, 0, 0);
                        break;
                    }
                }
                break;
            case 2:
                AbstractC22361AkM.A1P(obj3, obj4, obj5);
                Bs5 bs5 = (Bs5) this.A00;
                c08q = bs5.A0B;
                C23953BSq c23953BSq = bs5.A02;
                obj6 = c23953BSq.A00;
                bSb = (BSb) c23953BSq.A01;
                numA10 = Integer.valueOf(bSb.A04.size());
                CWH cwh = bSb.A00;
                c08q.invoke(obj6, numA10, obj, cwh != null ? cwh.A00 : null);
                break;
            case 3:
                AbstractC22361AkM.A1P(obj3, obj4, obj5);
                Bs5 bs52 = (Bs5) this.A00;
                c08q = bs52.A0B;
                C23953BSq c23953BSq2 = bs52.A02;
                obj6 = c23953BSq2.A00;
                numA10 = AbstractC93734aB.A10();
                bSb = (BSb) c23953BSq2.A01;
                CWH cwh2 = bSb.A00;
                c08q.invoke(obj6, numA10, obj, cwh2 != null ? cwh2.A00 : null);
                break;
            case 4:
                AbstractC22361AkM.A1P(obj3, obj4, obj5);
                C24822Blz c24822Blz = (C24822Blz) this.A00;
                C23953BSq c23953BSq3 = c24822Blz.A01;
                bSb = (BSb) c23953BSq3.A01;
                if (!bSb.A08) {
                    c08q = c24822Blz.A0B;
                    obj6 = c23953BSq3.A00;
                    numA10 = Integer.valueOf(bSb.A04.size());
                    CWH cwh22 = bSb.A00;
                    c08q.invoke(obj6, numA10, obj, cwh22 != null ? cwh22.A00 : null);
                    break;
                }
                break;
            case 5:
                AbstractC22361AkM.A1P(obj3, obj4, obj5);
                ((C1075453g) this.A00).A01(C18N.A0g());
                break;
            case 6:
                boolean zA1U = AnonymousClass001.A1U(obj);
                AbstractC22361AkM.A1P(obj3, obj4, obj5);
                if (zA1U) {
                    RecyclerView recyclerViewA00 = ((C24838BmF) this.A00).A02.A00();
                    if (recyclerViewA00 != null) {
                        recyclerViewA00.scrollBy(((int) ((r7.A01 * (recyclerViewA00.computeHorizontalScrollRange() - recyclerViewA00.computeHorizontalScrollExtent())) / (r7.A04.A00 - r7.A00))) - recyclerViewA00.computeHorizontalScrollOffset(), 0);
                        break;
                    }
                }
                break;
            case 7:
                AbstractC22361AkM.A1P(obj3, obj4, obj5);
                ((Bs8) this.A00).A07.ARf(new EmojiTabDataRenderedEvent());
                break;
            default:
                AbstractC22361AkM.A1P(obj3, obj4, obj5);
                ((C40907JXk) this.A00).A01((short) 2);
                break;
        }
        return C0Es.A00;
    }
}
