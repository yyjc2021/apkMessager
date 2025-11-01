package p000X;

import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* renamed from: X.Hoc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37354Hoc extends JB6 {
    public Window.Callback A00;
    public InterfaceC44069Kqa A01;
    public InterfaceC44595KzF A02;
    public InterfaceC44204Ksm A03;
    public Runnable A04;
    public ArrayList A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public static K2O A00(C37354Hoc c37354Hoc) {
        if (!c37354Hoc.A08) {
            InterfaceC44595KzF interfaceC44595KzF = c37354Hoc.A02;
            C42294K1z c42294K1z = new C42294K1z(c37354Hoc);
            C42286K1r c42286K1r = new C42286K1r(c37354Hoc);
            Toolbar toolbar = ((K27) interfaceC44595KzF).A09;
            toolbar.A0F = c42294K1z;
            toolbar.A0E = c42286K1r;
            ActionMenuView actionMenuView = toolbar.A0H;
            if (actionMenuView != null) {
                actionMenuView.A06 = c42294K1z;
                actionMenuView.A04 = c42286K1r;
            }
            c37354Hoc.A08 = true;
        }
        return ((K27) c37354Hoc.A02).A09.A0F();
    }
}
