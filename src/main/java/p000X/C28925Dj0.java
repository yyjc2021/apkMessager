package p000X;

import com.facebook.mig.input.phonenumber.countrypicker.MigCountryCodePickerDialogFragment;
import com.facebook.xapp.messaging.composer.sticker.event.StickerStoreClickEvent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Dj0 */
/* loaded from: classes6.dex */
public final class C28925Dj0 implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f1405$t;
    public final Object A00;

    public C28925Dj0(Object obj, int i) {
        this.f1405$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C89744Gn c89744Gn;
        switch (this.f1405$t) {
            case 0:
                Function2 function2 = (Function2) this.A00;
                C44871L9k c44871L9k = (C44871L9k) obj;
                Object obj2 = c44871L9k != null ? c44871L9k.A00.get(0) : null;
                C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.String");
                function2.invoke(obj2, c44871L9k != null ? c44871L9k.A00.get(1) : null);
                break;
            case 1:
            case 2:
            default:
                AbstractC22352AkD.A1R(this.A00);
                break;
            case 3:
                MigCountryCodePickerDialogFragment migCountryCodePickerDialogFragment = (MigCountryCodePickerDialogFragment) this.A00;
                C89744Gn c89744Gn2 = migCountryCodePickerDialogFragment.A00;
                if (c89744Gn2 != null) {
                    c89744Gn2.A00(obj);
                }
                migCountryCodePickerDialogFragment.A0z();
                return null;
            case 4:
                C1GB c1gbA0M = AbstractC22356AkH.A0M((C41681s6) this.A00);
                if (c1gbA0M != null && (c89744Gn = ((C25501Bxd) c1gbA0M).A08) != null) {
                    C170877yM.A00(c89744Gn, StickerStoreClickEvent.A03);
                    break;
                }
                break;
        }
        return C0Es.A00;
    }
}
