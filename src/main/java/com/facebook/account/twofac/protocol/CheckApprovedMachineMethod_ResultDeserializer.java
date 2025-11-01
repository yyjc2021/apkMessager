package com.facebook.account.twofac.protocol;

import com.facebook.common.json.FbJsonDeserializer;
import java.io.IOException;
import java.util.ArrayList;
import p000X.AbstractC44810L6p;
import p000X.AbstractC78133k5;
import p000X.AbstractC871143l;
import p000X.AnonymousClass001;
import p000X.C4MV;
import p000X.EnumC39391nP;
import p000X.MaO;

/* loaded from: classes9.dex */
public class CheckApprovedMachineMethod_ResultDeserializer extends FbJsonDeserializer {
    public CheckApprovedMachineMethod_ResultDeserializer() {
        this.A00 = CheckApprovedMachineMethod$Result.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws IOException {
        ArrayList arrayListA0t;
        try {
            CheckApprovedMachineMethod$Result checkApprovedMachineMethod$Result = new CheckApprovedMachineMethod$Result();
            if (abstractC78133k5.A19() != EnumC39391nP.A06) {
                abstractC78133k5.A2B();
                return null;
            }
            while (abstractC78133k5.A22() != EnumC39391nP.A02) {
                if ("data".equals(AbstractC44810L6p.A0q(abstractC78133k5))) {
                    if (abstractC78133k5.A19() == EnumC39391nP.A05) {
                        arrayListA0t = AnonymousClass001.A0t();
                        while (abstractC78133k5.A22() != EnumC39391nP.A01) {
                            CheckApprovedMachineMethod$ApprovalStatus checkApprovedMachineMethod$ApprovalStatusA00 = MaO.A00(abstractC78133k5);
                            if (checkApprovedMachineMethod$ApprovalStatusA00 != null) {
                                arrayListA0t.add(checkApprovedMachineMethod$ApprovalStatusA00);
                            }
                        }
                    } else {
                        arrayListA0t = null;
                    }
                    checkApprovedMachineMethod$Result.A00 = arrayListA0t;
                }
                abstractC78133k5.A2B();
            }
            return checkApprovedMachineMethod$Result;
        } catch (Exception e) {
            throw AbstractC871143l.A01(e);
        }
    }
}
