package com.fasterxml.jackson.datatype.guava.deser;

import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.fasterxml.jackson.databind.deser.std.FromStringDeserializer;
import com.google.common.base.Preconditions;
import p000X.AbstractC38141kx;
import p000X.AbstractC78133k5;
import p000X.C18O;
import p000X.C4MV;
import p000X.C83803uq;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public class HostAndPortDeserializer extends FromStringDeserializer {
    public static final HostAndPortDeserializer A00 = new HostAndPortDeserializer();
    public static final long serialVersionUID = 1;

    public HostAndPortDeserializer() {
        super(C83803uq.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C83803uq A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        boolean z;
        if (!abstractC78133k5.A1b(EnumC39391nP.A06)) {
            return (C83803uq) super.A0P(abstractC78133k5, c4mv);
        }
        AbstractC38141kx abstractC38141kx = (AbstractC38141kx) abstractC78133k5.A1B();
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G(ConstantsKt.DEVICE_ID_HOST);
        String strA0L = ((abstractC38141kxA0G == null && (abstractC38141kxA0G = abstractC38141kx.A0G("hostText")) == null) || abstractC38141kxA0G.A0a()) ? "" : abstractC38141kxA0G.A0L();
        AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kx.A0G(TraceFieldType.Port);
        if (abstractC38141kxA0G2 == null) {
            return C83803uq.A00(strA0L);
        }
        int iA06 = abstractC38141kxA0G2.A06();
        if (iA06 >= 0) {
            z = iA06 <= 65535;
        }
        Preconditions.checkArgument(z, "Port out of range: %s", iA06);
        C83803uq c83803uqA00 = C83803uq.A00(strA0L);
        Preconditions.checkArgument(!C18O.A1S(c83803uqA00.port), "Host has a port: %s", strA0L);
        String str = c83803uqA00.host;
        boolean z2 = c83803uqA00.hasBracketlessColons;
        C83803uq c83803uq = new C83803uq();
        c83803uq.host = str;
        c83803uq.port = iA06;
        c83803uq.hasBracketlessColons = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c83803uq;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer
    public /* bridge */ /* synthetic */ Object A16(C4MV c4mv, String str) {
        return C83803uq.A00(str);
    }
}
