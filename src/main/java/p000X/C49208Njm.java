package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* renamed from: X.Njm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49208Njm implements InterfaceC36329HOe {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public GDF A04;
    public HNJ A05;
    public C1YE A06;
    public MigColorScheme A07;

    @Override // p000X.InterfaceC36329HOe
    public ArrayList AKe() {
        C18N.A19();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.nativepagereply.toolstabiteminterface.ToolsTabItemInterfaceSpec", "createItemKey");
        try {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                i = 0;
                this.A00 = 0;
                i2 = 0;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i);
            while (true) {
                int size = arrayListA0u.size();
                if (i2 == -1) {
                    i2 = 0;
                    this.A00 = 0;
                }
                if (size >= i2) {
                    return arrayListA0u;
                }
                arrayListA0u.add(null);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36329HOe
    public ArrayList AKp() {
        C18N.A19();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.nativepagereply.toolstabiteminterface.ToolsTabItemInterfaceSpec", "createListItem");
        try {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                i = 0;
                this.A00 = 0;
                i2 = 0;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i);
            while (true) {
                int size = arrayListA0u.size();
                if (i2 == -1) {
                    i2 = 0;
                    this.A00 = 0;
                }
                if (size >= i2) {
                    return arrayListA0u;
                }
                arrayListA0u.add(null);
            }
        } finally {
            c1ye.A00();
        }
    }
}
