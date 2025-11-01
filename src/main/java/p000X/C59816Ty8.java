package p000X;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.facebook.messaging.reactions.M4MessageReactionsReactorsFragment;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ty8 */
/* loaded from: classes11.dex */
public final class C59816Ty8 implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f3429$t;
    public final Object A00;
    public final Object A01;

    public C59816Ty8(Object obj, Object obj2, int i) {
        this.f3429$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Integer numValueOf;
        Sl1 sl1;
        C59557TsM c59557TsM;
        switch (this.f3429$t) {
            case 0:
                InterfaceC89424Fb interfaceC89424Fb = (InterfaceC89424Fb) this.A00;
                Object obj = this.A01;
                TYP typ = AbstractC58510TKf.A00;
                interfaceC89424Fb.DGA(obj);
                break;
            case 1:
                S6H s6h = (S6H) this.A00;
                InterfaceC60177UCh interfaceC60177UCh = (InterfaceC60177UCh) this.A01;
                s6h.A03 = s6h.A05.ALI(interfaceC60177UCh, interfaceC60177UCh.Avp(), interfaceC60177UCh.BEG());
                break;
            case 2:
                ((C03G) this.A00).element = AbstractC57405Smj.A00(AbstractC57768Suq.A00, (S78) this.A01);
                break;
            case 3:
                return new C58630Ta3((U99) this.A01, (UAR) this.A00, C05A.A0E());
            case 4:
                C58426TEu c58426TEu = (C58426TEu) this.A00;
                Object obj2 = this.A01;
                if (c58426TEu == null) {
                    return obj2;
                }
                SnapshotStateList snapshotStateList = c58426TEu.A01;
                if (snapshotStateList.isEmpty()) {
                    c59557TsM = c58426TEu.A03;
                } else {
                    C59557TsM c59557TsM2 = c58426TEu.A03;
                    C57121Seq c57121Seq = new C57121Seq();
                    c57121Seq.A00 = c59557TsM2;
                    c57121Seq.A01 = c59557TsM2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    int size = snapshotStateList.size();
                    for (int i = 0; i < size; i++) {
                        ((Function1) snapshotStateList.get(i)).invoke(c57121Seq);
                    }
                    c59557TsM = c57121Seq.A01;
                }
                c58426TEu.A03 = c59557TsM;
                return c59557TsM == null ? obj2 : c59557TsM;
            case 5:
                C59844Tyb c59844Tyb = (C59844Tyb) this.A00;
                Object obj3 = this.A01;
                C11000Sk c11000Sk = c59844Tyb.A00;
                if (c11000Sk.A0b) {
                    TsZ tsZ = c11000Sk.A0I;
                    int i2 = 0;
                    C24940yw c24940yw = new C24940yw(obj3, 0);
                    THU thuA00 = tsZ.A00();
                    while (true) {
                        try {
                            numValueOf = null;
                            if (i2 >= tsZ.A00) {
                                thuA00.A0P();
                                sl1 = null;
                            } else if (thuA00.A0g(i2) && AbstractC165627oS.A1Z(thuA00.A0L(i2), c24940yw)) {
                                sl1 = new Sl1();
                            } else {
                                int[] iArr = thuA00.A09;
                                int i3 = i2 + 1;
                                int iA06 = (i3 < thuA00.A03 ? iArr[(i3 * 5) + 4] : thuA00.A05) - AbstractC56226RyZ.A06(i2 * 5, iArr);
                                for (int i4 = 0; i4 < iA06; i4++) {
                                    if (AbstractC165627oS.A1Z(thuA00.A0M(i2, i4), c24940yw)) {
                                        numValueOf = Integer.valueOf(i4);
                                        sl1 = new Sl1();
                                    }
                                }
                                i2++;
                            }
                        } finally {
                            thuA00.A0P();
                        }
                    }
                    sl1.A00 = i2;
                    sl1.A01 = numValueOf;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (sl1 != null) {
                        return AbstractC12100Xa.A0e(c11000Sk.A0y(), C11000Sk.A0L(c11000Sk, sl1.A00));
                    }
                }
                return C17700kr.A00;
            default:
                M4MessageReactionsReactorsFragment m4MessageReactionsReactorsFragment = (M4MessageReactionsReactorsFragment) this.A00;
                C45040LLi c45040LLi = (C45040LLi) this.A01;
                if (m4MessageReactionsReactorsFragment.A0F != null) {
                    M4MessageReactionsReactorsFragment.A0B(m4MessageReactionsReactorsFragment);
                    ImmutableList immutableListA01 = m4MessageReactionsReactorsFragment.A0F.A01();
                    int i5 = m4MessageReactionsReactorsFragment.A01;
                    if ((i5 == 0 || (immutableListA01 != null && (c45040LLi = (C45040LLi) m4MessageReactionsReactorsFragment.A0W.get(immutableListA01.get(i5 - 1))) != null)) && !c45040LLi.A02(false)) {
                        C45040LLi.A01(c45040LLi);
                        break;
                    }
                }
                break;
        }
        return C0Es.A00;
    }
}
