package p000X;

import android.content.res.Resources;
import android.os.Bundle;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.privacy.e2ee.EncryptedBlob;
import java.io.Serializable;

/* renamed from: X.Cfu */
/* loaded from: classes6.dex */
public abstract class AbstractC26571Cfu {
    public static final BW5 A00(AbstractC48312Ay abstractC48312Ay) throws Resources.NotFoundException {
        EnumC22700Aq0 enumC22700Aq0;
        int i;
        int i2;
        Bundle bundleRequireArguments = abstractC48312Ay.requireArguments();
        C273418w c273418wA00 = C273518x.A00(81928);
        C271918d c271918dA00 = C271918d.A00(101105);
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(abstractC48312Ay);
        boolean z = bundleRequireArguments.getBoolean("IsMetaAiExtraKey");
        Serializable serializableA00 = AbstractC069908w.A00(bundleRequireArguments, EnumC22700Aq0.class, "BlockTypeExtraKey");
        C0RQ c22477AmH = new C22477AmH(26, abstractC48312Ay, c273418wA00);
        C187868si c187868si = new C187868si(abstractC48312Ay, 8);
        C0RQ c187868si2 = new C187868si(abstractC48312Ay, 7);
        Resources resourcesA05 = AbstractC93744aC.A05(abstractC48312Ay);
        if (z && serializableA00 == (enumC22700Aq0 = EnumC22700Aq0.A02)) {
            i = 2132027549;
        } else {
            enumC22700Aq0 = EnumC22700Aq0.A02;
            if (serializableA00 == enumC22700Aq0) {
                i = 2132027548;
            } else {
                i = 2132032457;
                if (z) {
                    i = 2132032458;
                }
            }
        }
        CharSequence charSequenceA0k = AbstractC93744aC.A0k(resourcesA05, i);
        if (serializableA00 != enumC22700Aq0) {
            String strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A05(abstractC48312Ay), 2132032455);
            AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(abstractC48312Ay.requireContext(), new ViewOnClickListenerC27913DEm(c187868si2, 6), migColorSchemeA0V, (EFW) c271918dA00.get());
            C0DK c0dkA0H = AbstractC165637oT.A0H(abstractC48312Ay.requireContext());
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append((Object) charSequenceA0k);
            sbA0k.append(' ');
            c0dkA0H.A03(AnonymousClass001.A0e(strA0k, sbA0k));
            charSequenceA0k = AbstractC22364AkP.A09(c0dkA0H, abstractC30254EFdA0h, strA0k);
            C24750yX.A0K(charSequenceA0k, C18M.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1));
        }
        Resources resourcesA052 = AbstractC93744aC.A05(abstractC48312Ay);
        if (z && serializableA00 == enumC22700Aq0) {
            i2 = 2132027551;
        } else if (serializableA00 == enumC22700Aq0) {
            i2 = 2132027550;
        } else {
            i2 = 2132032459;
            if (z) {
                i2 = 2132032460;
            }
        }
        String string = resourcesA052.getString(i2);
        CAZ cazA00 = CAZ.A00(COA.A07, null);
        String strA0k2 = AbstractC93744aC.A0k(AbstractC93744aC.A05(abstractC48312Ay), 2132027552);
        ViewOnClickListenerC27913DEm viewOnClickListenerC27913DEm = new ViewOnClickListenerC27913DEm(c187868si, 6);
        String string2 = AbstractC93744aC.A05(abstractC48312Ay).getString(serializableA00 == enumC22700Aq0 ? 2132032455 : 2132032456);
        if (serializableA00 == enumC22700Aq0) {
            c22477AmH = c187868si2;
        }
        return new BW5(new BT7(viewOnClickListenerC27913DEm, new ViewOnClickListenerC27913DEm(c22477AmH, 6), strA0k2, string2), cazA00, charSequenceA0k, null, string, null, false, true);
    }
}
