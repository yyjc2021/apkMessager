package p000X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewStructure;
import com.facebook.messaging.emoji.composerwithtext.EmojiPickerBottomSheet;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import java.util.Calendar;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class E53 extends C0RQ implements C08Q {

    /* renamed from: $t */
    public final int f1592$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E53(int i, Object obj, Object obj2) {
        super(4);
        this.f1592$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        C39504Iq7 c39504Iq7;
        C39504Iq7 c39504Iq72;
        switch (this.f1592$t) {
            case 0:
                int iA01 = AnonymousClass001.A01(obj);
                int iA012 = AnonymousClass001.A01(obj2);
                ((ViewStructure) this.A01).setDimens(iA01, iA012, 0, 0, AnonymousClass001.A01(obj3) - iA01, AnonymousClass001.A01(obj4) - iA012);
                break;
            case 1:
                String str = (String) obj;
                String str2 = (String) obj2;
                float fA00 = C18N.A00(obj3);
                float fA002 = C18N.A00(obj4);
                C24750yX.A0I(str, str2);
                MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment = (MsgrQuicksnapViewerFragment) this.A01;
                C27844D9j c27844D9j = (C27844D9j) C273418w.A0D(msgrQuicksnapViewerFragment.A0K);
                C23934BRl c23934BRl = (C23934BRl) this.A00;
                c27844D9j.A03(MsgrQuicksnapViewerFragment.A08(c23934BRl));
                CHG chg = MigBottomSheetDialogFragment.A00;
                C29295DqK c29295DqK = C29295DqK.A00;
                Bundle bundleA0C = AbstractC22356AkH.A0C(c29295DqK, 1);
                bundleA0C.putString("selected_emoji", null);
                EmojiPickerBottomSheet emojiPickerBottomSheet = new EmojiPickerBottomSheet();
                emojiPickerBottomSheet.setArguments(bundleA0C);
                emojiPickerBottomSheet.A01 = c29295DqK;
                emojiPickerBottomSheet.A00 = new DMD(emojiPickerBottomSheet, msgrQuicksnapViewerFragment, c23934BRl, str, str2, fA00, fA002);
                emojiPickerBottomSheet.A0x(msgrQuicksnapViewerFragment.getChildFragmentManager(), "magic_words_emoji_picker_fragment_tag");
                break;
            case 2:
                String str3 = (String) obj;
                Number number = (Number) obj2;
                String str4 = (String) obj3;
                String str5 = (String) obj4;
                C24750yX.A0G(str3, 0);
                EnumC46568MFv enumC46568MFvValueOf = EnumC46568MFv.valueOf(AbstractC93754aD.A0t(str3));
                if (number == null) {
                    throw AnonymousClass001.A0O();
                }
                NFY.A00((View) this.A00, enumC46568MFvValueOf, (NFY) this.A01, AbstractC27657CzS.A01(String.valueOf(number.longValue())), str4, str5);
                C24750yX.A0F(null);
                throw C0RU.createAndThrow();
            case 3:
                JWN jwn = (JWN) obj;
                C41744Jmp c41744Jmp = (C41744Jmp) obj2;
                int iA013 = AnonymousClass001.A01(obj3);
                Function0 function0 = (Function0) obj4;
                C24750yX.A0I(jwn, c41744Jmp);
                C24750yX.A0G(function0, 3);
                C41754Jmz c41754Jmz = null;
                if ((jwn instanceof C39504Iq7) && (c39504Iq72 = (C39504Iq7) jwn) != null) {
                    c41754Jmz = c39504Iq72.A01;
                }
                IQT.A05(c41754Jmz, (IQT) this.A01, c41744Jmp, Integer.valueOf(iA013), function0, jwn.A00, AbstractC22352AkD.A02(this.A00));
                break;
            case 4:
                JWN jwn2 = (JWN) obj;
                int iA014 = AnonymousClass001.A01(obj3);
                C24750yX.A0I(jwn2, obj2);
                C24750yX.A0G(obj4, 3);
                if ((jwn2 instanceof C39504Iq7) && (c39504Iq7 = (C39504Iq7) jwn2) != null) {
                    C41754Jmz c41754Jmz2 = c39504Iq7.A01;
                    C08S c08s = ((C38497INq) this.A01).A09;
                    ImagineGeneratedMedia imagineGeneratedMedia = c41754Jmz2.A01;
                    if (imagineGeneratedMedia != null) {
                        c08s.invoke(imagineGeneratedMedia, obj2, Integer.valueOf(iA014), obj4, Integer.valueOf(((JWN) c39504Iq7).A00), Integer.valueOf(AbstractC22352AkD.A02(this.A00)));
                        break;
                    }
                }
                break;
            default:
                int iA015 = AnonymousClass001.A01(obj2);
                int iA016 = AnonymousClass001.A01(obj3);
                int iA017 = AnonymousClass001.A01(obj4);
                Calendar calendar = Calendar.getInstance();
                C40945JZa c40945JZa = (C40945JZa) this.A00;
                if (c40945JZa != null) {
                    calendar.setTime(c40945JZa.A05);
                }
                calendar.set(iA015, iA016, iA017);
                TaskViewModel taskViewModel = ((INE) this.A01).A02;
                C22384Akk c22384Akk = taskViewModel.A02;
                C22384Akk.A02(C22384Akk.A00(c22384Akk.A02.A01), EnumC40070Izk.A0E, CO1.A04, c22384Akk);
                taskViewModel.A0B(AbstractC22354AkF.A0z(calendar));
                break;
        }
        return C0Es.A00;
    }
}
