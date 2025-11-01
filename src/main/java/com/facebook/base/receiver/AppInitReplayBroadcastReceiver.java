package com.facebook.base.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.LinkedList;
import java.util.stream.Collectors;
import p000X.AbstractC10760Rg;
import p000X.AbstractC19630oQ;
import p000X.C0DX;
import p000X.C14500dh;
import p000X.C18960nH;
import p000X.C18C;
import p000X.C19510oB;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class AppInitReplayBroadcastReceiver extends BroadcastReceiver {
    public static final LinkedList A01 = new LinkedList();
    public static final LinkedList A00 = new LinkedList();

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int iA01 = C0DX.A01(1142214918);
        C24750yX.A0G(context, 0);
        C24750yX.A0G(intent, 1);
        C18960nH.A0F("AppInitBroadcast", AbstractC10760Rg.A0Z("Received broadcast during app init: ", intent.getAction()));
        LinkedList linkedList = A01;
        synchronized (linkedList) {
            try {
                linkedList.push(intent);
                C19510oB.A06(AbstractC19630oQ.A55, String.valueOf(linkedList.size()));
                C19510oB.A06(AbstractC19630oQ.A53, (String) linkedList.stream().map(new C18C(C14500dh.A00, 0)).collect(Collectors.joining(", ")));
            } catch (Throwable th) {
                C0DX.A0D(1410107245, iA01, intent);
                throw th;
            }
        }
        C0DX.A0D(1438656871, iA01, intent);
    }
}
