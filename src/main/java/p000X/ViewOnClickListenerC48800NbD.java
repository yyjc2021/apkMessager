package p000X;

import android.view.View;
import com.facebook.browser.lite.views.BrowserLiteErrorScreen;

/* renamed from: X.NbD, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class ViewOnClickListenerC48800NbD implements View.OnClickListener {
    public final InterfaceC50561OYr A00;
    public final InterfaceC50550OYb A01;
    public final LVK A02;
    public final C47667MmD A03;
    public final /* synthetic */ BrowserLiteErrorScreen A04;

    public ViewOnClickListenerC48800NbD(InterfaceC50561OYr interfaceC50561OYr, InterfaceC50550OYb interfaceC50550OYb, BrowserLiteErrorScreen browserLiteErrorScreen, LVK lvk, C47667MmD c47667MmD) {
        this.A04 = browserLiteErrorScreen;
        this.A03 = c47667MmD;
        this.A02 = lvk;
        this.A01 = interfaceC50550OYb;
        this.A00 = interfaceC50561OYr;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        O6G o6gA00;
        int iA05 = C0DX.A05(-1110852130);
        this.A03.A00.cancel();
        BrowserLiteErrorScreen browserLiteErrorScreen = this.A04;
        browserLiteErrorScreen.A02 = "back";
        O6F o6fA06 = this.A02.A06();
        if (o6fA06.historyEntryList.size() != 0 && (o6gA00 = o6fA06.A00(o6fA06.currentIndex)) != null) {
            if (!((LLK) this.A01).A1P.contains(o6gA00.A03)) {
            }
        } else if (this.A01.Bqj(1)) {
            browserLiteErrorScreen.A00();
        } else {
            this.A00.AGK(2, null);
        }
        C0DX.A0B(-998125490, iA05);
    }
}
