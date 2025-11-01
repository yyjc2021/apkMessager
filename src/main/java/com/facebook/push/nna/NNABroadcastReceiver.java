package com.facebook.push.nna;

import android.content.Context;
import android.content.Intent;
import p000X.AbstractC10200Or;
import p000X.AbstractC22520tV;
import p000X.AbstractC272018e;
import p000X.AbstractC44812L6r;
import p000X.C0HT;
import p000X.C0NL;
import p000X.C18960nH;
import p000X.C46850MSu;
import p000X.N0z;

/* loaded from: classes9.dex */
public class NNABroadcastReceiver extends AbstractC22520tV {
    public C46850MSu A00;

    @Override // p000X.C0Mf
    public void A05(Context context, Intent intent, C0NL c0nl) {
        intent.getAction();
        this.A00 = (C46850MSu) AbstractC272018e.A07(context, 132534);
        AbstractC44812L6r.A1F(context);
        C46850MSu c46850MSu = this.A00;
        N0z n0z = c46850MSu.A02.A00;
        synchronized (n0z) {
            try {
                int i = n0z.A01;
                n0z.A01 = i + 1;
                if (i == 0) {
                    n0z.A00++;
                    if (!n0z.A05) {
                        n0z.A02 = n0z.A09.A01.now();
                    }
                    n0z.A05 = true;
                }
                C0HT.A00(n0z.A07);
            } finally {
            }
        }
        try {
            Context context2 = c46850MSu.A00;
            intent.setClass(context2, NNAService.class);
            if (AbstractC10200Or.A00(context2, intent) == null) {
            }
            c0nl.setResult(-1, null, null);
        } finally {
            n0z.A00();
            C18960nH.A03(C46850MSu.class, "Failed to start service");
        }
    }
}
