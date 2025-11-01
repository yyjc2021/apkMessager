package p000X;

import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableSet;
import java.util.Map;

/* renamed from: X.EMh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30419EMh implements InterfaceC36380HQf {
    public static final ImmutableSet A03;
    public InterfaceC36371HPw A00;
    public InterfaceC36371HPw A01;
    public Map A02;

    static {
        ImmutableSet immutableSetA05 = ImmutableSet.A05(ClientDataSourceIdentifier.A0l, ClientDataSourceIdentifier.A10, ClientDataSourceIdentifier.A0q, ClientDataSourceIdentifier.A0i);
        C24750yX.A0C(immutableSetA05);
        A03 = immutableSetA05;
    }

    @Override // p000X.InterfaceC36380HQf
    public void CCP(InterfaceC36393HQs interfaceC36393HQs, Exception exc) {
    }

    @Override // p000X.InterfaceC36380HQf
    public void CQW(EnumC32530FOg enumC32530FOg, InterfaceC36393HQs interfaceC36393HQs, G65 g65, Integer num, Object obj, String str, int i, boolean z) {
        AbstractC22360AkL.A1O(num, enumC32530FOg);
        if (num == C0RG.A01 || num == C0RG.A0j) {
            DataSourceIdentifier dataSourceIdentifier = (DataSourceIdentifier) this.A02.get(interfaceC36393HQs);
            if (!A03.contains(dataSourceIdentifier)) {
                InterfaceC36371HPw interfaceC36371HPw = this.A01;
                if (interfaceC36371HPw != null && obj != null) {
                    String str2 = obj instanceof String ? (String) obj : "";
                    if (dataSourceIdentifier == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    interfaceC36371HPw.DBU(enumC32530FOg, dataSourceIdentifier, g65, str2, str, i, !z);
                }
                InterfaceC36371HPw interfaceC36371HPw2 = this.A00;
                if (interfaceC36371HPw2 == null || obj == null) {
                    return;
                }
                String str3 = obj instanceof String ? (String) obj : "";
                if (dataSourceIdentifier == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                interfaceC36371HPw2.DBU(enumC32530FOg, dataSourceIdentifier, g65, str3, str, i, !z);
            }
        }
    }

    @Override // p000X.InterfaceC36380HQf
    public void CSN(G65 g65, Object obj) {
        InterfaceC36371HPw interfaceC36371HPw = this.A01;
        if (interfaceC36371HPw == null || obj == null) {
            return;
        }
        interfaceC36371HPw.CSM(g65, obj instanceof String ? (String) obj : "");
    }

    @Override // p000X.InterfaceC36380HQf
    public void CTs(InterfaceC36393HQs interfaceC36393HQs, G65 g65, Object obj) {
        C24750yX.A0G(interfaceC36393HQs, 0);
        DataSourceIdentifier dataSourceIdentifier = (DataSourceIdentifier) this.A02.get(interfaceC36393HQs);
        if (!A03.contains(dataSourceIdentifier)) {
            InterfaceC36371HPw interfaceC36371HPw = this.A01;
            if (interfaceC36371HPw != null && obj != null) {
                String str = obj instanceof String ? (String) obj : "";
                if (dataSourceIdentifier == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                interfaceC36371HPw.DBV(dataSourceIdentifier, g65, str);
            }
            InterfaceC36371HPw interfaceC36371HPw2 = this.A00;
            if (interfaceC36371HPw2 == null || obj == null) {
                return;
            }
            String str2 = obj instanceof String ? (String) obj : "";
            if (dataSourceIdentifier == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            interfaceC36371HPw2.DBV(dataSourceIdentifier, g65, str2);
        }
    }
}
