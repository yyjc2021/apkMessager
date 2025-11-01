package p000X;

import com.facebook.messaging.threadview.iconpicker.ThreadIconPickerActivity;

/* renamed from: X.Gjo */
/* loaded from: classes7.dex */
public final class C35057Gjo implements InterfaceC36341HOq {
    public final /* synthetic */ ThreadIconPickerActivity A00;

    public C35057Gjo(ThreadIconPickerActivity threadIconPickerActivity) {
        this.A00 = threadIconPickerActivity;
    }

    @Override // p000X.InterfaceC36341HOq
    public void C4G() {
        ThreadIconPickerActivity threadIconPickerActivity = this.A00;
        C125865w9 c125865w9 = threadIconPickerActivity.A01;
        if (c125865w9 == null) {
            C24750yX.A0O("errorDialogs");
            throw C0RU.createAndThrow();
        }
        GD1 gd1 = new GD1(threadIconPickerActivity.getResources());
        gd1.A05 = AbstractC22360AkL.A0q(threadIconPickerActivity);
        gd1.A00(2132023187);
        gd1.A01 = threadIconPickerActivity;
        GRP.A01(gd1, c125865w9);
    }

    @Override // p000X.InterfaceC36341HOq
    public void onSuccess() {
        this.A00.finish();
    }
}
