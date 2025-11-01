package p000X;

import java.security.GeneralSecurityException;
import redex.C$StoreFenceHelper;

/* renamed from: X.REb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54619REb implements InterfaceC55751Rnv {
    public PjI A00;
    public PjK A01;
    public RKR A02;
    public QRP A03;
    public Integer A04;
    public String A05;

    public static C54619REb A00(PjI typeUrl, PjK value, RKR keyMaterialType, Integer outputPrefixType, String idRequirement) throws GeneralSecurityException {
        if (value == PjK.RAW) {
            if (outputPrefixType != null) {
                throw AbstractC44810L6p.A0w("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (outputPrefixType == null) {
            throw AbstractC44810L6p.A0w("Keys with output prefix type different from raw should have an id requirement.");
        }
        C54619REb c54619REb = new C54619REb();
        c54619REb.A05 = idRequirement;
        c54619REb.A03 = AbstractC53963Qjz.A01(idRequirement);
        c54619REb.A02 = keyMaterialType;
        c54619REb.A00 = typeUrl;
        c54619REb.A01 = value;
        c54619REb.A04 = outputPrefixType;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54619REb;
    }

    @Override // p000X.InterfaceC55751Rnv
    public QRP B2y() {
        return this.A03;
    }
}
