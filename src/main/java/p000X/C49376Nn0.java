package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.ohai.ohaiconfigprovider.base.OHAIConfig;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.Nn0 */
/* loaded from: classes9.dex */
public final class C49376Nn0 implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f2887$t;
    public final Object A00;
    public final Object A01;

    public C49376Nn0(Object obj, Object obj2, int i) {
        this.f2887$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.InterfaceC162207iM
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) throws NumberFormatException {
        int iOrdinal;
        HT4 ht4;
        C0NH c0nh;
        EnumC16870jG enumC16870jG;
        String str;
        InterfaceC50689Och interfaceC50689Och;
        OVF ovf;
        MX4 mx4A01;
        Object objBAr;
        List listA01;
        OU6 ou6;
        Throwable thA1I;
        HT4 ht42;
        Object objBAr2;
        switch (this.f2887$t) {
            case 0:
                ImmutableList immutableListAoe = (interfaceC50532OXf == null || (interfaceC50689Och = (InterfaceC50689Och) interfaceC50532OXf.BAr()) == null) ? null : interfaceC50689Och.Aoe();
                if (immutableListAoe != null) {
                    int size = immutableListAoe.size();
                    Set set = (Set) this.A00;
                    if (size != set.size()) {
                        ((C46944MXl) this.A01).A04.CqM(EnumC16870jG.LOGGING, "ArDelivery", AbstractC10760Rg.A0C(set.size(), immutableListAoe.size(), "# of effects in request = ", " is different from response's fetchArEffects.size = "));
                    }
                    C46944MXl c46944MXl = (C46944MXl) this.A01;
                    Iterator<E> it = immutableListAoe.iterator();
                    while (it.hasNext()) {
                        InterfaceC50786OeG interfaceC50786OeGAl5 = ((InterfaceC50688Ocg) it.next()).Al5();
                        if (interfaceC50786OeGAl5 == null) {
                            c0nh = c46944MXl.A04;
                            enumC16870jG = EnumC16870jG.LOGGING;
                            str = "ArEffectsFlmCapabilityQueryResponse.FetchArEffects.Effect is null.";
                        } else {
                            String id = interfaceC50786OeGAl5.getId();
                            if (id == null) {
                                c0nh = c46944MXl.A04;
                                enumC16870jG = EnumC16870jG.LOGGING;
                                str = "ArEffectsFlmCapabilityQueryResponse.FetchArEffects.Effect has no id.";
                            } else {
                                interfaceC50786OeGAl5.BMY();
                                if (interfaceC50786OeGAl5.BMY()) {
                                    c46944MXl.A01.remove(id);
                                }
                            }
                        }
                    }
                    C18N.A1I(C273418w.A0A(c46944MXl.A03.A00), NCC.A00(), true);
                    return;
                }
                c0nh = ((C46944MXl) this.A01).A04;
                enumC16870jG = EnumC16870jG.LOGGING;
                str = "ArEffectsFlmCapabilityQueryResponse.FetchArEffects is null.";
                c0nh.CqM(enumC16870jG, "ArDelivery", str);
                return;
            case 1:
                if (interfaceC50532OXf == null || (objBAr = interfaceC50532OXf.BAr()) == null) {
                    ovf = (OVF) this.A00;
                    mx4A01 = N6Z.A01(AnonymousClass001.A0P("Query failed"));
                } else {
                    ovf = (OVF) this.A00;
                    mx4A01 = N6Z.A00(((C49871O1x) this.A01).A04.invoke(objBAr));
                }
                ovf.CcJ(mx4A01);
                return;
            case 2:
                MIR mir = null;
                if (interfaceC50532OXf != null && (ht4 = (HT4) interfaceC50532OXf.BAr()) != null) {
                    mir = (MIR) ht4.A0h(MIR.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -802908752);
                }
                MTX mtx = (MTX) this.A01;
                if (mir != null && ((iOrdinal = mir.ordinal()) == 3 || iOrdinal == 2 || iOrdinal == 1)) {
                    throw new NullPointerException("this$0");
                }
                C273418w.A06(mtx.A02).DBI("attribution_sdk:GraphQLAttributionEventComplianceActionProvider", AnonymousClass001.A0Z(mir, "Unsupported compliance action: ", AnonymousClass001.A0k()));
                AnonymousClass001.A0Z(mir, "Unsupported compliance action: ", AnonymousClass001.A0k());
                throw new NullPointerException("onFailure");
            case 3:
                if (interfaceC50532OXf == null || (ht42 = (HT4) interfaceC50532OXf.BAr()) == null) {
                    return;
                }
                C47758Mnh c47758Mnh = (C47758Mnh) this.A00;
                TreeJNI treeJNIA0L = ht42.A0L(-1051247816, LhG.class, 2125338305);
                if (treeJNIA0L == null || !AbstractC22353AkE.A1X(treeJNIA0L)) {
                    return;
                }
                c47758Mnh.A00.A1X(treeJNIA0L.getBooleanValue(807440269));
                return;
            case 4:
                if (interfaceC50532OXf == null) {
                    ou6 = (OU6) this.A00;
                    thA1I = ECF.A1I("Empty OHAI Config Result");
                } else {
                    InterfaceC39441nf interfaceC39441nf = (InterfaceC39441nf) interfaceC50532OXf.BAr();
                    if (interfaceC39441nf != null) {
                        HT4 ht43 = (HT4) interfaceC39441nf;
                        C24750yX.A0G(ht43, 0);
                        if (ht43.A0L(-1860062992, Lh9.class, 1971050922) == null) {
                            listA01 = C17700kr.A00;
                        } else {
                            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                            HT4 ht4A0J = C18N.A0J(ht43, Lh9.class, -1860062992, 1971050922);
                            if (ht4A0J == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            C4GG c4ggA0h = AbstractC93754aD.A0h(ht4A0J, C45620Lh8.class, -132824333, -1148343628);
                            C24750yX.A0C(c4ggA0h);
                            while (c4ggA0h.hasNext()) {
                                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0h);
                                if (ht4A0V.hasFieldValue(-1134673157) && ht4A0V.A0t(1904812937) != null && ht4A0V.hasFieldValue(-1135030649) && ht4A0V.hasFieldValue(-1136162707) && ht4A0V.hasFieldValue(-1122256621) && ht4A0V.A0t(766686014) != null && ht4A0V.A0t(-1670470950) != null) {
                                    int intValue = ht4A0V.getIntValue(-1134673157);
                                    String strA0t = ht4A0V.A0t(1904812937);
                                    if (strA0t == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    int intValue2 = ht4A0V.getIntValue(-1135030649);
                                    int intValue3 = ht4A0V.getIntValue(-1136162707);
                                    int intValue4 = ht4A0V.getIntValue(-1122256621);
                                    String strA0t2 = ht4A0V.A0t(766686014);
                                    if (strA0t2 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    long j = Long.parseLong(strA0t2);
                                    String strA0t3 = ht4A0V.A0t(-1670470950);
                                    if (strA0t3 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    builderA0x.add((Object) new OHAIConfig(strA0t, intValue, intValue2, intValue3, intValue4, j, Long.parseLong(strA0t3)));
                                } else {
                                    C18960nH.A0E("FBMessagingOHAIConfigFetcher", "Missing required fields in OHAI Config");
                                }
                            }
                            listA01 = C1C4.A01(builderA0x);
                        }
                        ((OU6) this.A00).CYB(listA01);
                        return;
                    }
                    ou6 = (OU6) this.A00;
                    thA1I = ECF.A1I("Empty OHAI Config Response");
                }
                ((C44874L9o) ou6).A00.onFailure(thA1I);
                return;
            default:
                if (interfaceC50532OXf == null || (objBAr2 = interfaceC50532OXf.BAr()) == null) {
                    ((AbstractC62992t9) this.A00).setException(AnonymousClass001.A0T("Bloks payload is null"));
                    return;
                }
                JT1 jt1A01 = AbstractC36921HfV.A01((C58462jc) objBAr2, (C104284ub) C273418w.A0D(((NDl) this.A01).A03));
                Object obj = this.A00;
                if (jt1A01 == null) {
                    ((AbstractC62992t9) obj).setException(AnonymousClass001.A0T("Bloks payload could not be parsed"));
                    return;
                } else {
                    ECF.A1Z(obj, jt1A01);
                    return;
                }
        }
    }
}
