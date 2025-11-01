package p000X;

import android.content.Intent;
import android.net.Uri;
import androidx.activity.result.ActivityResult;
import com.facebook.messaging.model.messages.Message;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DFl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27938DFl implements C0NP {

    /* renamed from: $t */
    public final int f1200$t;
    public final Object A00;
    public final Object A01;

    public C27938DFl(Object obj, Object obj2, int i) {
        this.f1200$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.C0NP
    public /* bridge */ /* synthetic */ void Bnz(Object obj) {
        ImmutableList immutableList;
        String str;
        if (this.f1200$t == 0) {
            ((C40889JWs) this.A00).A00();
            Function1 function1 = (Function1) this.A01;
            if (function1 != null) {
                function1.invoke(obj);
                return;
            }
            return;
        }
        ActivityResult activityResult = (ActivityResult) obj;
        if (activityResult.A00 == -1) {
            Intent intent = activityResult.A01;
            C24750yX.A0K(intent, "null cannot be cast to non-null type android.content.Intent");
            Message message = (Message) intent.getParcelableExtra("message");
            if (message == null || (immutableList = message.A18) == null) {
                return;
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                Uri uri = ((MediaResource) it.next()).A0G;
                if (uri != null) {
                    arrayListA0t.add(uri);
                }
            }
            C22572Anr c22572Anr = (C22572Anr) this.A01;
            C80113nm c80113nm = c22572Anr.A04;
            if (c80113nm == null) {
                str = "rpStore";
            } else {
                c80113nm.A00.invoke(new C185288nX(arrayListA0t));
                InterfaceC22289Aj9 interfaceC22289Aj9 = c22572Anr.A03;
                if (interfaceC22289Aj9 != null) {
                    interfaceC22289Aj9.CrE();
                    AbstractC10740Re abstractC10740Re = (AbstractC10740Re) ((C03G) this.A00).element;
                    if (abstractC10740Re != null) {
                        abstractC10740Re.A00();
                        return;
                    }
                    return;
                }
                str = "activeDrawerSharedState";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }
}
