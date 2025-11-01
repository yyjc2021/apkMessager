package com.facebook.common.json;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.google.common.base.Preconditions;
import java.util.LinkedHashMap;
import p000X.AbstractC10760Rg;
import p000X.AbstractC38111ku;
import p000X.AbstractC39461ni;
import p000X.AbstractC78133k5;
import p000X.AbstractC91914Qt;
import p000X.C0RU;
import p000X.C18M;
import p000X.C37991kY;
import p000X.C4MV;
import p000X.C79393mV;
import p000X.EnumC39391nP;

/* loaded from: classes4.dex */
public class LinkedHashMapDeserializer extends JsonDeserializer {
    public JsonDeserializer A00;
    public JsonDeserializer A01;
    public boolean A02 = false;
    public final AbstractC38111ku A03;
    public final Class A04;

    public LinkedHashMapDeserializer(AbstractC38111ku abstractC38111ku) {
        AbstractC38111ku abstractC38111kuA0G = abstractC38111ku.A0G(0);
        Preconditions.checkNotNull(abstractC38111kuA0G);
        Class cls = abstractC38111kuA0G._class;
        this.A04 = cls;
        Preconditions.checkArgument(cls == String.class || Enum.class.isAssignableFrom(cls), "Map keys must be a String or an enum.");
        this.A03 = abstractC38111ku.A0G(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C79393mV {
        EnumC39391nP enumC39391nPA19;
        EnumC39391nP enumC39391nP;
        Object objA0P;
        AbstractC91914Qt abstractC91914QtA1k = abstractC78133k5.A1k();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!abstractC78133k5.A1U() || (enumC39391nPA19 = abstractC78133k5.A19()) == (enumC39391nP = EnumC39391nP.A09)) {
            abstractC78133k5.A2B();
        } else {
            if (enumC39391nPA19 != EnumC39391nP.A06) {
                throw new C79393mV(abstractC78133k5.A1h(), C18M.A00(731));
            }
            if (!this.A02) {
                Class cls = this.A04;
                if (cls != String.class) {
                    Preconditions.checkNotNull(abstractC91914QtA1k);
                    this.A00 = ((C37991kY) abstractC91914QtA1k).A0c(c4mv, cls);
                }
                this.A02 = true;
            }
            if (this.A01 == null) {
                if (abstractC91914QtA1k == null) {
                    Preconditions.checkNotNull(abstractC91914QtA1k);
                    throw C0RU.createAndThrow();
                }
                this.A01 = ((C37991kY) abstractC91914QtA1k).A0b(c4mv, this.A03);
            }
            while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02) {
                if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                    String strA1q = abstractC78133k5.A1q();
                    abstractC78133k5.A22();
                    EnumC39391nP enumC39391nPA192 = abstractC78133k5.A19();
                    JsonDeserializer jsonDeserializer = this.A01;
                    if (enumC39391nPA192 == enumC39391nP) {
                        objA0P = null;
                    } else {
                        objA0P = jsonDeserializer.A0P(abstractC78133k5, c4mv);
                        if (objA0P == null) {
                        }
                    }
                    String strA0P = strA1q;
                    if (this.A00 != null) {
                        Preconditions.checkNotNull(abstractC91914QtA1k);
                        AbstractC78133k5 abstractC78133k5A05 = abstractC91914QtA1k.A09().A05(AbstractC10760Rg.A0k("\"", strA1q, "\""));
                        abstractC78133k5A05.A22();
                        strA0P = this.A00.A0P(abstractC78133k5A05, c4mv);
                    }
                    linkedHashMap.put(strA0P, objA0P);
                }
            }
        }
        return linkedHashMap;
    }
}
