package com.facebook.messaging.database.threads;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.secure.content.delegate.SameKeyContentProviderDelegate;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C0LV;
import p000X.C0Z3;
import p000X.C18O;
import p000X.C19p;
import p000X.C1C7;
import p000X.C28231Dh;
import p000X.C32792Fby;
import p000X.C44A;
import p000X.C91824Qk;
import p000X.EGU;
import p000X.EYK;
import p000X.GCQ;
import p000X.InterfaceC12750aj;
import p000X.InterfaceC90234Iy;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public class MessagesDbContentProvider extends C0Z3 {

    /* loaded from: classes7.dex */
    public class Impl extends SameKeyContentProviderDelegate {
        public GCQ A00;
        public InterfaceC12750aj A01;
        public InterfaceC12750aj A02;

        public Impl(C0Z3 c0z3) {
            super(c0z3);
        }

        public static FbUserSession A01(Impl impl) {
            InterfaceC90234Iy interfaceC90234Iy;
            ViewerContext viewerContextBO7;
            Context context = ((C0LV) impl).A00.getContext();
            return (context == null || ((viewerContextBO7 = (interfaceC90234Iy = (InterfaceC90234Iy) C28231Dh.A01(context, 66268)).BO7()) == null && (viewerContextBO7 = interfaceC90234Iy.B3g()) == null) || viewerContextBO7.mUserId == null) ? C19p.A07 : C18O.A0C().A06(viewerContextBO7);
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public int A0U(Uri uri, ContentValues contentValues, String str, String[] strArr) {
            throw AnonymousClass001.A0p();
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public int A0V(Uri uri, String str, String[] strArr) {
            if (!((C32792Fby) C1C7.A04(A01(this), 99408)).A02.equals(uri)) {
                throw AnonymousClass001.A0p();
            }
            if (((C44A) C1C7.A04(A01(this), 32933)).A00 instanceof C91824Qk) {
                return 0;
            }
            ((C44A) C1C7.A04(A01(this), 32933)).A00.AFI();
            return 0;
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public Cursor A0X(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
            C02M.A05("MessagesDbContentProvider.doQuery", 1812944643);
            try {
                Cursor cursorA03 = this.A00.A00(uri).A03(uri, strArr, str, strArr2, str2);
                C02M.A02(-2003099492);
                return cursorA03;
            } catch (Throwable th) {
                C02M.A02(-514915630);
                throw th;
            }
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public Uri A0Y(Uri uri, ContentValues contentValues) {
            throw AnonymousClass001.A0p();
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public String A0a(Uri uri) {
            throw AnonymousClass001.A0p();
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public synchronized void A0b() {
            C02M.A05("MessagesDbContentProvider.onInitialize", -1079197730);
            try {
                this.A02 = EGU.A00(this, 9);
                this.A01 = EGU.A00(this, 10);
                C32792Fby c32792Fby = (C32792Fby) C1C7.A04(A01(this), 99408);
                GCQ gcq = new GCQ();
                this.A00 = gcq;
                String str = c32792Fby.A06;
                InterfaceC12750aj interfaceC12750aj = this.A02;
                EYK eyk = new EYK();
                eyk.A00 = interfaceC12750aj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                gcq.A01(eyk, str, "thread_summaries");
                GCQ gcq2 = this.A00;
                InterfaceC12750aj interfaceC12750aj2 = this.A01;
                EYK eyk2 = new EYK();
                eyk2.A00 = interfaceC12750aj2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                gcq2.A01(eyk2, str, "messages");
                C02M.A00(1360829777);
            } catch (Throwable th) {
                C02M.A00(-2046991514);
                throw th;
            }
        }
    }
}
