package com.facebook.contacts.provider;

import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.secure.content.delegate.SameKeyContentProviderDelegate;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0Z3;
import p000X.C18N;
import p000X.C18Q;
import p000X.C1BN;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C472926b;
import p000X.C473126d;
import p000X.C8NJ;
import p000X.EnumC32504FMx;
import p000X.EnumC473326g;
import p000X.Ft0;
import p000X.GLW;

/* loaded from: classes7.dex */
public class ContactsConnectionsProvider$Impl extends SameKeyContentProviderDelegate {
    public final C0M4 A00;
    public final C0M4 A01;
    public volatile UriMatcher A02;

    public ContactsConnectionsProvider$Impl(C0Z3 c0z3) {
        super(c0z3);
        this.A01 = C271818c.A00(66356);
        this.A00 = C271918d.A00(16740);
    }

    private UriMatcher A01() {
        String str;
        if (this.A02 == null) {
            UriMatcher uriMatcher = new UriMatcher(-1);
            for (Integer num : C0RG.A00(10)) {
                String str2 = Ft0.A09;
                String strA01 = GLW.A01(num);
                String strA02 = GLW.A02(num);
                switch (num.intValue()) {
                    case 1:
                    case 4:
                    case 8:
                        str = "/#";
                        break;
                    case 2:
                    case 3:
                    case 6:
                    case 7:
                    default:
                        str = "";
                        break;
                    case 5:
                    case 9:
                        str = "/*";
                        break;
                }
                uriMatcher.addURI(str2, AbstractC10760Rg.A0k(strA01, strA02, str), num.intValue() + 1);
            }
            this.A02 = uriMatcher;
        }
        return this.A02;
    }

    private void A02(FbUserSession fbUserSession, EnumC32504FMx enumC32504FMx, boolean z) {
        C8NJ c8nj = (C8NJ) this.A01.get();
        C473126d c473126dA00 = ((C472926b) this.A00.get()).A00("contacts connections link type");
        c473126dA00.A04 = ImmutableList.m411of((Object) enumC32504FMx);
        c473126dA00.A0C = z;
        c473126dA00.A01 = EnumC473326g.A06;
        c8nj.A00(fbUserSession, c473126dA00);
    }

    private void A03(FbUserSession fbUserSession, ImmutableList immutableList, String str, boolean z) {
        C8NJ c8nj = (C8NJ) this.A01.get();
        C473126d c473126dA00 = ((C472926b) this.A00.get()).A00("contacts connections link type and prefix");
        c473126dA00.A03 = str;
        c473126dA00.A04 = immutableList;
        c473126dA00.A0C = z;
        c473126dA00.A01 = EnumC473326g.A06;
        c8nj.A00(fbUserSession, c473126dA00);
    }

    @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
    public int A0U(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw AnonymousClass001.A0p();
    }

    @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
    public int A0V(Uri uri, String str, String[] strArr) {
        throw AnonymousClass001.A0p();
    }

    @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
    public Cursor A0X(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ImmutableList immutableList;
        EnumC32504FMx enumC32504FMx;
        C8NJ c8nj;
        C473126d c473126dA01;
        A0c();
        int iMatch = A01().match(uri);
        FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
        if (iMatch == 1) {
            c8nj = (C8NJ) this.A01.get();
            c473126dA01 = ((C472926b) this.A00.get()).A00("contacts connections doQuery");
            immutableList = EnumC32504FMx.A01;
        } else {
            if (iMatch != 2) {
                if (iMatch != 3) {
                    if (iMatch == 4) {
                        A02(fbUserSessionA06, EnumC32504FMx.FRIEND, true);
                    } else if (iMatch == 5) {
                        immutableList = EnumC32504FMx.A02;
                    } else if (iMatch == 6) {
                        A03(fbUserSessionA06, EnumC32504FMx.A02, C18N.A0w(uri.getPathSegments(), 2), true);
                    } else if (iMatch == 8) {
                        enumC32504FMx = EnumC32504FMx.PAGE;
                    } else if (iMatch == 9) {
                        immutableList = EnumC32504FMx.A06;
                    } else {
                        if (iMatch != 10) {
                            throw AnonymousClass002.A05(uri, "Unknown URL ", AnonymousClass001.A0k());
                        }
                        A03(fbUserSessionA06, EnumC32504FMx.A06, C18N.A0w(uri.getPathSegments(), 2), false);
                    }
                    Preconditions.checkState(false, "ContactsConnectionProvider only supports ContactDatabaseCursorIterator.");
                    throw C0RU.createAndThrow();
                }
                enumC32504FMx = EnumC32504FMx.FRIEND;
                A02(fbUserSessionA06, enumC32504FMx, false);
                Preconditions.checkState(false, "ContactsConnectionProvider only supports ContactDatabaseCursorIterator.");
                throw C0RU.createAndThrow();
            }
            immutableList = EnumC32504FMx.A01;
            String strA0w = C18N.A0w(uri.getPathSegments(), 2);
            c8nj = (C8NJ) this.A01.get();
            c473126dA01 = ((C472926b) this.A00.get()).A01("contacts connections fbid", strA0w);
        }
        c473126dA01.A04 = immutableList;
        c8nj.A00(fbUserSessionA06, c473126dA01);
        Preconditions.checkState(false, "ContactsConnectionProvider only supports ContactDatabaseCursorIterator.");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
    public Uri A0Y(Uri uri, ContentValues contentValues) {
        throw AnonymousClass001.A0p();
    }

    @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
    public String A0a(Uri uri) {
        if (A01().match(uri) > 0) {
            return "vnd.android.cursor.item/vnd.com.facebook.katana.provider.contacts";
        }
        throw AnonymousClass002.A05(uri, "Unknown URL ", AnonymousClass001.A0k());
    }
}
