package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes7.dex */
public final class GwH implements S2B {
    public final /* synthetic */ int A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ InterfaceC881248q A03;
    public final /* synthetic */ C185128nE A04;
    public final /* synthetic */ G6C A05;
    public final /* synthetic */ C35465Gsm A06;
    public final /* synthetic */ C31979Ewj A07;
    public final /* synthetic */ G8e A08;
    public final /* synthetic */ MigColorScheme A09;
    public final /* synthetic */ ImmutableList A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ ScheduledExecutorService A0C;

    public GwH(View view, FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, C185128nE c185128nE, G6C g6c, C35465Gsm c35465Gsm, C31979Ewj c31979Ewj, G8e g8e, MigColorScheme migColorScheme, ImmutableList immutableList, String str, ScheduledExecutorService scheduledExecutorService, int i) {
        this.A07 = c31979Ewj;
        this.A03 = interfaceC881248q;
        this.A02 = fbUserSession;
        this.A00 = i;
        this.A0C = scheduledExecutorService;
        this.A0B = str;
        this.A0A = immutableList;
        this.A06 = c35465Gsm;
        this.A05 = g6c;
        this.A04 = c185128nE;
        this.A08 = g8e;
        this.A09 = migColorScheme;
        this.A01 = view;
    }

    @Override // p000X.S2B
    public void onClick(View view) {
        C31979Ewj c31979Ewj = this.A07;
        InterfaceC881248q interfaceC881248q = this.A03;
        FbUserSession fbUserSession = this.A02;
        int i = this.A00;
        ScheduledExecutorService scheduledExecutorService = this.A0C;
        String str = this.A0B;
        ImmutableList immutableList = this.A0A;
        C35465Gsm c35465Gsm = this.A06;
        G6C g6c = this.A05;
        C31979Ewj.A06(this.A01, fbUserSession, interfaceC881248q, this.A04, g6c, c35465Gsm, c31979Ewj, this.A08, this.A09, immutableList, str, scheduledExecutorService, i);
    }
}
