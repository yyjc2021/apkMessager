package p000X;

import com.facebook.xapp.messaging.threadview.model.highlightstab.HighlightsTabBirthdayReplyMetadata;
import com.facebook.xapp.messaging.threadview.model.highlightstab.HighlightsTabMetadata;
import dalvik.annotation.optimization.NeverInline;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Sq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC113195Sq {
    public static final HighlightsTabBirthdayReplyMetadata A00(C7FU c7fu) {
        Integer numA0X = null;
        if (c7fu != null && AbstractC93754aD.A01(c7fu) == -781451409) {
            JSONObject jSONObject = c7fu.A00;
            if (!jSONObject.isNull("birthday_age")) {
                numA0X = AbstractC93744aC.A0X("birthday_age", jSONObject);
            }
        }
        HighlightsTabBirthdayReplyMetadata highlightsTabBirthdayReplyMetadata = new HighlightsTabBirthdayReplyMetadata();
        highlightsTabBirthdayReplyMetadata.A00 = numA0X;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return highlightsTabBirthdayReplyMetadata;
    }

    @NeverInline
    public static final C154427Jf A01(C7FU c7fu) {
        Integer numA0X = (c7fu == null || AbstractC93754aD.A01(c7fu) != 943560295) ? null : AbstractC93744aC.A0X("entry_point", c7fu.A00);
        C154427Jf c154427Jf = new C154427Jf();
        c154427Jf.A00 = numA0X;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c154427Jf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0053 A[PHI: r5
      0x0053: PHI (r5v11 X.636) = (r5v3 X.636), (r5v12 X.636) binds: [B:36:0x00a9, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final HighlightsTabMetadata A02(InterfaceC113135Si interfaceC113135Si) {
        C7FS c7fs;
        boolean zA0C;
        AnonymousClass636 anonymousClass636;
        EnumC140076h0 enumC140076h0;
        MJB mjb;
        InterfaceC161617hP interfaceC161617hPA00;
        AbstractC187648sH abstractC187648sHA02;
        String strOptString;
        InterfaceC161617hP interfaceC161617hP = null;
        if (interfaceC113135Si == 0) {
            return null;
        }
        AbstractC187648sH abstractC187648sH = (AbstractC187648sH) interfaceC113135Si;
        AbstractC187648sH abstractC187648sHA022 = abstractC187648sH.A02(AnonymousClass634.class, "highlights_tab_metadata");
        C7FV c7fv = abstractC187648sHA022 != null ? new C7FV(abstractC187648sHA022.A00) : null;
        AbstractC187648sH abstractC187648sHA023 = abstractC187648sH.A02(AnonymousClass635.class, "highlights_tab_custom_card_metadata");
        if (abstractC187648sHA023 != null) {
            c7fs = new C7FS(abstractC187648sHA023.A00);
            zA0C = c7fs.A0C("is_custom_card");
        } else {
            c7fs = null;
            zA0C = false;
        }
        if (c7fv != null && (abstractC187648sHA02 = c7fv.A02(C7FT.class, "moment_card_metadata")) != null) {
            JSONObject jSONObject = abstractC187648sHA02.A00;
            if (!jSONObject.isNull("moment_card_type") && (strOptString = jSONObject.optString("moment_card_type")) != null) {
                anonymousClass636 = AnonymousClass636.A05;
                anonymousClass636.momentTypeString = strOptString;
            }
            enumC140076h0 = (EnumC140076h0) c7fv.A09("reply_source_type", EnumC140076h0.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
            if (enumC140076h0 != null) {
            }
        } else if (c7fs == null || (mjb = (MJB) c7fs.A09("moment", MJB.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)) == null) {
            anonymousClass636 = AnonymousClass636.A09;
            if (c7fv != null) {
                enumC140076h0 = null;
            } else {
                enumC140076h0 = (EnumC140076h0) c7fv.A09("reply_source_type", EnumC140076h0.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                if (enumC140076h0 != null) {
                    int iOrdinal = enumC140076h0.ordinal();
                    if (iOrdinal == 1) {
                        interfaceC161617hPA00 = A00((C7FU) c7fv.A02(C7FU.class, "reply_metadata"));
                    } else if (iOrdinal == 2) {
                        interfaceC161617hPA00 = A01((C7FU) c7fv.A02(C7FU.class, "reply_metadata"));
                    }
                    interfaceC161617hP = interfaceC161617hPA00;
                }
            }
        } else {
            switch (mjb.ordinal()) {
                case 1:
                    anonymousClass636 = AnonymousClass636.A07;
                    break;
                case 2:
                    anonymousClass636 = AnonymousClass636.A02;
                    break;
                case 3:
                    anonymousClass636 = AnonymousClass636.A06;
                    break;
                case 4:
                    anonymousClass636 = AnonymousClass636.A08;
                    break;
                case 6:
                    anonymousClass636 = AnonymousClass636.A03;
                    break;
                case 7:
                    anonymousClass636 = AnonymousClass636.A04;
                    break;
            }
            if (c7fv != null) {
            }
        }
        return new HighlightsTabMetadata(enumC140076h0, anonymousClass636, interfaceC161617hP, zA0C);
    }
}
