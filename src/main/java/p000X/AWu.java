package p000X;

import android.text.Editable;
import com.facebook.messaging.msys.thread.writewithai.fragment.WriteWithAiDialogFragment;
import com.facebook.messaging.publicidentity.usernames.quickpromotion.fragments.C0171x405582b1;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import java.io.Serializable;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public final class AWu extends C0L1 implements Function0 {

    /* renamed from: $t */
    public final int f840$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public AWu(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        String str2;
        this.f840$t = i;
        switch (i) {
            case 0:
                cls = WriteWithAiDialogFragment.class;
                str = "handleApplyClicked()V";
                i2 = 0;
                str2 = "handleApplyClicked";
                break;
            case 1:
                cls = C0171x405582b1.class;
                str = "doOnConfirmButtonClick()V";
                i2 = 0;
                str2 = "doOnConfirmButtonClick";
                break;
            case 2:
                cls = C21274AFd.class;
                str = "isAudioAhead()Z";
                i2 = 0;
                str2 = "isAudioAhead";
                break;
            default:
                cls = C21274AFd.class;
                str = "isVideoAhead()Z";
                i2 = 0;
                str2 = "isVideoAhead";
                break;
        }
        super(i2, obj, cls, str2, str, i2);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C09Z c09z;
        String string;
        boolean zA1T;
        switch (this.f840$t) {
            case 0:
                WriteWithAiDialogFragment writeWithAiDialogFragment = (WriteWithAiDialogFragment) this.receiver;
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                BTO btoA02 = ((C23149Ay1) writeWithAiDialogFragment.A09.getValue()).A02();
                if ((btoA02 == null || (string = btoA02.A01) == null) && (string = writeWithAiDialogFragment.requireArguments().getString("WriteWithAiDialogFragment.arg_original_text")) == null) {
                    throw AnonymousClass001.A0O();
                }
                C207889tm c207889tm = writeWithAiDialogFragment.A04;
                if (c207889tm != null) {
                    Serializable serializable = writeWithAiDialogFragment.requireArguments().getSerializable("WriteWithAiDialogFragment.arg_entry_point");
                    C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.messaging.msys.thread.writewithai.model.WriteWithAiEntryPoint");
                    boolean zA1W = C18O.A1W(serializable, C70z.A0B);
                    writeWithAiDialogFragment.requireArguments().getParcelable("WriteWithAiDialogFragment.arg_send_to_user");
                    C24750yX.A0G(string, 0);
                    if (zA1W) {
                        Editable editable = (Editable) c207889tm.A01.invoke();
                        int iA01 = AnonymousClass001.A01(c207889tm.A03.invoke());
                        int iA012 = AnonymousClass001.A01(c207889tm.A02.invoke());
                        if (iA01 <= iA012) {
                            editable.replace(iA01, iA012, string);
                            c207889tm.A04.invoke(editable);
                        }
                    } else {
                        c207889tm.A04.invoke(string);
                    }
                    c207889tm.A00.invoke();
                }
                boolean zA01 = C0A8.A01(writeWithAiDialogFragment.mFragmentManager);
                c09z = writeWithAiDialogFragment;
                if (zA01) {
                    c09z.A0z();
                }
                return C0Es.A00;
            case 1:
                C09Z c09z2 = (C09Z) this.receiver;
                CHG chg = MigBottomSheetDialogFragment.A00;
                c09z = c09z2;
                c09z.A0z();
                return C0Es.A00;
            case 2:
                C21274AFd c21274AFd = (C21274AFd) this.receiver;
                zA1T = C18O.A1T((AbstractC165647oU.A0B(c21274AFd.A08) > AbstractC165647oU.A0B(c21274AFd.A09) ? 1 : (AbstractC165647oU.A0B(c21274AFd.A08) == AbstractC165647oU.A0B(c21274AFd.A09) ? 0 : -1)));
                return Boolean.valueOf(zA1T);
            default:
                C21274AFd c21274AFd2 = (C21274AFd) this.receiver;
                zA1T = false;
                if (AbstractC165647oU.A0B(c21274AFd2.A08) <= AbstractC165647oU.A0B(c21274AFd2.A09)) {
                    zA1T = true;
                }
                return Boolean.valueOf(zA1T);
        }
    }
}
