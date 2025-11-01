package com.facebook.messaging.threadview.messagelist.layoutmanager;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.widget.recyclerview.BetterLinearLayoutManager;
import p000X.C0K4;
import p000X.C135906Yv;
import p000X.C24750yX;
import p000X.C43591vq;
import p000X.C43651vw;

/* loaded from: classes4.dex */
public abstract class ThreadMessageListLayoutManager extends BetterLinearLayoutManager {
    public FbUserSession A00;
    public C135906Yv A01;
    public C0K4 A02;

    @Override // com.facebook.widget.recyclerview.BetterLinearLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1c(C43591vq c43591vq, C43651vw c43651vw) {
        C24750yX.A0G(c43591vq, 0);
        C24750yX.A0G(c43651vw, 1);
        if (!((Boolean) this.A02.getValue()).booleanValue()) {
            C135906Yv c135906Yv = this.A01;
            c135906Yv.A00 = C135906Yv.A01(c135906Yv);
        }
        super.A1c(c43591vq, c43651vw);
        boolean zBooleanValue = ((Boolean) this.A02.getValue()).booleanValue();
        C135906Yv c135906Yv2 = this.A01;
        if (zBooleanValue) {
            c135906Yv2.A03(c43591vq, c43651vw);
        } else if (c135906Yv2.A00 != null) {
            c135906Yv2.A02(c43591vq, c43651vw);
        }
    }
}
