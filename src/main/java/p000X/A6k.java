package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.pinnedmessages.plugins.production.contextmenu.PinMessageV2ContextMenuItemPluginImplementation;
import java.util.List;

/* loaded from: classes5.dex */
public final class A6k implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f714$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public A6k(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        this.f714$t = i;
        this.A03 = obj3;
        this.A01 = obj2;
        this.A00 = obj;
        this.A04 = str;
        this.A02 = obj4;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws NumberFormatException {
        switch (this.f714$t) {
            case 0:
                dialogInterface.dismiss();
                PinMessageV2ContextMenuItemPluginImplementation pinMessageV2ContextMenuItemPluginImplementation = (PinMessageV2ContextMenuItemPluginImplementation) this.A03;
                PinMessageV2ContextMenuItemPluginImplementation.A00((View) this.A02, (ThreadKey) this.A00, (ThreadSummary) this.A01, pinMessageV2ContextMenuItemPluginImplementation, this.A04);
                break;
            case 1:
                super/*X.9fw*/.A01((View) this.A03, (Message) this.A01, this.A04);
                break;
            case 2:
                super/*X.9fw*/.A01((View) this.A03, (Message) this.A01, this.A04);
                break;
            default:
                GAR gar = (GAR) this.A03;
                GAR.A00((Context) this.A00, (FbUserSession) this.A01, gar, this.A04, (List) this.A02);
                break;
        }
    }
}
