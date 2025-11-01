package com.facebook.messaging.memories.viewer.activity;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.messaging.memories.messagecontext.MemoryMessageContext;
import com.facebook.messaging.memories.model.MemoryPostsendMessageModel;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.memories.viewer.MemoryPostSendViewerFragment;
import java.util.List;
import p000X.AbstractC08940Hq;
import p000X.AbstractC165597oP;
import p000X.AbstractC18130li;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22361AkM;
import p000X.AbstractC26442CdZ;
import p000X.AbstractC27652CzN;
import p000X.AbstractC50862Ofx;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1CO;
import p000X.C21L;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C36341hb;
import p000X.C41161r5;
import p000X.DI4;
import p000X.DI5;
import p000X.ECE;
import p000X.EnumC198219Yb;
import p000X.InterfaceC877446q;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MemoryViewerActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public C41161r5 A01;
    public boolean A02;
    public final InterfaceC877446q A04 = new DI5(this, 1);
    public final C273418w A03 = C273518x.A00(65995);
    public final C36341hb A05 = AbstractC22358AkJ.A0g();

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A2n() {
        C41161r5 c41161r5;
        String str;
        super.A2n();
        if (!this.A02) {
            c41161r5 = this.A01;
            if (c41161r5 == null) {
                c41161r5.A06();
                return;
            }
            str = "contentViewManager";
        } else if (this.A00 == null) {
            str = "fbUserSession";
        } else {
            if (C18N.A1X(C1CO.A08(), 36322525541321784L)) {
                ((C21L) C273418w.A0D(this.A03)).A04(getApplicationContext(), "577272808032929");
            }
            c41161r5 = this.A01;
            if (c41161r5 == null) {
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        String str;
        C41161r5 c41161r5;
        MemoryPostSendViewerFragment memoryPostSendViewerFragment;
        Bundle bundleA0G;
        OpaqueParcelable opaqueParcelable;
        String str2;
        super.A31(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
        View viewAVz = this.A04.AVz();
        C24750yX.A0K(viewAVz, "null cannot be cast to non-null type android.view.ViewGroup");
        this.A01 = C41161r5.A03((ViewGroup) viewAVz, BH4(), new DI4(this, 5), false);
        setIntent(getIntent());
        long longExtra = getIntent().getLongExtra("memory_server_id", -1L);
        String stringExtra = getIntent().getStringExtra("message_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("memory_id");
        String str3 = stringExtra2 != null ? stringExtra2 : "";
        long longExtra2 = getIntent().getLongExtra("attachment_pk", 0L);
        long longExtra3 = getIntent().getLongExtra("entrypoint_type", 6L);
        if (longExtra != -1) {
            long longExtra4 = getIntent().getLongExtra("time_ago_ms", 0L);
            String stringExtra3 = getIntent().getStringExtra(ECE.A00(78));
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            int intExtra = getIntent().getIntExtra(AbstractC50862Ofx.A00(MinidumpReader.MODULE_FULL_SIZE), 0);
            int intExtra2 = getIntent().getIntExtra(AbstractC50862Ofx.A00(107), 0);
            int intExtra3 = getIntent().getIntExtra(AbstractC165597oP.A00(743), EnumC198219Yb.A04.modeId);
            List listA01 = AbstractC27652CzN.A01(getIntent(), MemoryMessageContext.class, AbstractC165597oP.A00(742));
            if (listA01 == null) {
                listA01 = C17700kr.A00;
            }
            boolean booleanExtra = getIntent().getBooleanExtra(ECE.A00(69), false);
            long longExtra5 = getIntent().getLongExtra(AbstractC165597oP.A00(778), -1L);
            int intExtra4 = getIntent().getIntExtra(AbstractC165597oP.A00(779), -1);
            C17700kr c17700kr = C17700kr.A00;
            MemoryViewModel memoryViewModel = new MemoryViewModel(null, Integer.valueOf(intExtra4), Long.valueOf(longExtra5), null, "", "", null, stringExtra3, null, "", stringExtra, c17700kr, c17700kr, listA01, intExtra, intExtra2, intExtra3, longExtra, longExtra4, 6L, false, booleanExtra, false);
            c41161r5 = this.A01;
            if (c41161r5 != null) {
                memoryPostSendViewerFragment = new MemoryPostSendViewerFragment();
                bundleA0G = C18N.A0G();
                opaqueParcelable = new OpaqueParcelable(memoryViewModel);
                str2 = "arg_memory_view_model";
                bundleA0G.putParcelable(str2, opaqueParcelable);
                memoryPostSendViewerFragment.setArguments(bundleA0G);
                if (c41161r5.Baj()) {
                    return;
                }
                c41161r5.DA5(memoryPostSendViewerFragment, "memory_post_send_viewer_fragment");
                return;
            }
            str = "contentViewManager";
        } else if (!AbstractC18130li.A0Q(stringExtra)) {
            if (this.A00 != null) {
                c41161r5 = this.A01;
                if (c41161r5 != null) {
                    MemoryPostsendMessageModel memoryPostsendMessageModel = new MemoryPostsendMessageModel();
                    memoryPostsendMessageModel.A00 = stringExtra;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    memoryPostSendViewerFragment = new MemoryPostSendViewerFragment();
                    bundleA0G = C18N.A0G();
                    opaqueParcelable = new OpaqueParcelable(memoryPostsendMessageModel);
                    str2 = "arg_memory_message_model";
                    bundleA0G.putParcelable(str2, opaqueParcelable);
                    memoryPostSendViewerFragment.setArguments(bundleA0G);
                    if (c41161r5.Baj()) {
                    }
                }
                str = "contentViewManager";
            }
            str = "fbUserSession";
        } else if (longExtra2 != 0) {
            if (this.A00 != null) {
                C41161r5 c41161r52 = this.A01;
                if (c41161r52 != null) {
                    AbstractC26442CdZ.A00(c41161r52, "", longExtra2, longExtra3);
                    return;
                }
                str = "contentViewManager";
            }
            str = "fbUserSession";
        } else {
            if (AbstractC18130li.A0Q(str3)) {
                C18960nH.A0G("MemoryViewerActivity", "No valid memory id or message id found for Memory Viewer Activity");
                return;
            }
            this.A02 = true;
            if (this.A00 != null) {
                C41161r5 c41161r53 = this.A01;
                if (c41161r53 != null) {
                    AbstractC26442CdZ.A00(c41161r53, str3, 0L, longExtra3);
                    return;
                }
                str = "contentViewManager";
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C41161r5 c41161r5 = this.A01;
        if (c41161r5 == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        c41161r5.A07();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(-1874227285);
        super.onStop();
        C0DX.A07(-650017679, iA00);
    }
}
