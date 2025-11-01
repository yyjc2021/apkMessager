package p000X;

import com.facebook.messaging.montage.model.MontageCard;
import kotlin.jvm.functions.Function2;

/* renamed from: X.7BW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7BW extends C0RQ implements Function2 {
    public static final C7BW A00 = new C7BW();

    public C7BW() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        MontageCard montageCard = (MontageCard) obj;
        MontageCard montageCard2 = (MontageCard) obj2;
        C24750yX.A0I(montageCard, montageCard2);
        return Boolean.valueOf(C18O.A1T((montageCard.A05 > montageCard2.A05 ? 1 : (montageCard.A05 == montageCard2.A05 ? 0 : -1))));
    }
}
