package p000X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "Deprecated API. Need to keep the class around until we support STAX events on MK (T154125557)", replaceWith = @ReplaceWith(expression = "Create an event handler and use the events fired from MessageListChangeTracker", imports = {}))
/* renamed from: X.6p9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144636p9 implements LifecycleEventObserver {
    public int A00;
    public int A01;
    public InterfaceC164647mX A02;
    public InterfaceC164647mX A03;
    public InterfaceC164647mX A04;
    public Map A05;
    public boolean A06;
    public boolean A07;
    public final FbUserSession A08;
    public final C273418w A09;
    public final InterfaceC22191AhK A0A;
    public final Map A0B;
    public final Map A0C;
    public final Context A0D;

    public C144636p9(Context context, FbUserSession fbUserSession, InterfaceC22191AhK interfaceC22191AhK) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(interfaceC22191AhK, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A0D = context;
        this.A0A = interfaceC22191AhK;
        this.A08 = fbUserSession;
        this.A09 = C273318u.A01(context, 67096);
        this.A05 = new HashMap();
        this.A0C = new HashMap();
        this.A0B = new HashMap();
        this.A06 = true;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C24750yX.A0G(event, 1);
        int iOrdinal = event.ordinal();
        if (iOrdinal == 3) {
            this.A07 = true;
        } else if (iOrdinal == 2) {
            this.A07 = false;
        }
    }
}
