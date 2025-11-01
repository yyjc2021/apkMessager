package com.facebook.messaging.database.threads;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.facebook.secure.content.delegate.SameKeyContentProviderDelegate;
import p000X.AbstractC058503g;
import p000X.AbstractC10760Rg;
import p000X.AbstractC272018e;
import p000X.AbstractC34183GBg;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C0LV;
import p000X.C0Z3;
import p000X.C28919Diu;
import p000X.C33755Fv5;
import p000X.C44A;
import p000X.EYM;
import p000X.GCQ;
import p000X.InterfaceC12750aj;
import p000X.InterfaceC90234Iy;

/* loaded from: classes.dex */
public class ThreadsDbPropertiesContentProvider extends C0Z3 {

    /* loaded from: classes7.dex */
    public class Impl extends SameKeyContentProviderDelegate {
        public InterfaceC12750aj A00;
        public GCQ A01;
        public InterfaceC12750aj A02;

        public Impl(C0Z3 c0z3) {
            super(c0z3);
            this.A01 = new GCQ();
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public int A0U(Uri uri, ContentValues contentValues, String str, String[] strArr) {
            throw AnonymousClass001.A0p();
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public int A0V(Uri uri, String str, String[] strArr) {
            C02M.A05("ThreadsDbPropertiesContentProvider.doDelete", 1666887189);
            try {
                AbstractC34183GBg abstractC34183GBgA00 = this.A01.A00(uri);
                if (!(abstractC34183GBgA00 instanceof EYM)) {
                    throw AnonymousClass001.A0p();
                }
                int iDelete = ((C44A) ((EYM) abstractC34183GBgA00).A00.A00.get()).A00.AVx().delete("properties", str, strArr);
                C02M.A02(-1765658704);
                return iDelete;
            } catch (Throwable th) {
                C02M.A02(523835802);
                throw th;
            }
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public Cursor A0X(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
            C02M.A05("ThreadsDbPropertiesContentProvider.doQuery", -1436659212);
            try {
                Cursor cursorA03 = this.A01.A00(uri).A03(uri, strArr, str, strArr2, str2);
                C02M.A02(-256948174);
                return cursorA03;
            } catch (Throwable th) {
                C02M.A02(-696753685);
                throw th;
            }
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public Uri A0Y(Uri uri, ContentValues contentValues) {
            C02M.A05("ThreadsDbPropertiesContentProvider.doInsert", -150009284);
            try {
                AbstractC34183GBg abstractC34183GBgA00 = this.A01.A00(uri);
                if (!(abstractC34183GBgA00 instanceof EYM)) {
                    throw AnonymousClass001.A0p();
                }
                SQLiteDatabase sQLiteDatabaseAVx = ((C44A) ((EYM) abstractC34183GBgA00).A00.A00.get()).A00.AVx();
                AbstractC058503g.A00(1641023058);
                sQLiteDatabaseAVx.replaceOrThrow("properties", null, contentValues);
                AbstractC058503g.A00(-98628458);
                C02M.A02(1436376519);
                return null;
            } catch (Throwable th) {
                C02M.A02(-809182996);
                throw th;
            }
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public String A0a(Uri uri) {
            throw AnonymousClass001.A0p();
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public synchronized void A0b() {
            C02M.A05("ThreadsDbPropertiesContentProvider.Impl.onInitialize", 916668058);
            try {
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(((C0LV) this).A00.getContext(), 65552);
                this.A00 = new C28919Diu(interfaceC90234Iy, this, 3);
                C28919Diu c28919Diu = new C28919Diu(interfaceC90234Iy, this, 4);
                this.A02 = c28919Diu;
                C33755Fv5 c33755Fv5 = (C33755Fv5) c28919Diu.get();
                GCQ gcq = new GCQ();
                this.A01 = gcq;
                gcq.A01(new EYM(this), AbstractC10760Rg.A0k(c33755Fv5.A00.getPackageName(), ".", "threads_properties"), "properties");
                C02M.A00(1700578800);
            } catch (Throwable th) {
                C02M.A00(1271048286);
                throw th;
            }
        }
    }
}
