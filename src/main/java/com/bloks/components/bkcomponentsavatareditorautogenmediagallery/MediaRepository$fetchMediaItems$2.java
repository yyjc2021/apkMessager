package com.bloks.components.bkcomponentsavatareditorautogenmediagallery;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C09K;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0RG;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C37635HuA;
import p000X.C37636HuB;
import p000X.C41004Jab;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

@DebugMetadata(m488c = "com.bloks.components.bkcomponentsavatareditorautogenmediagallery.MediaRepository$fetchMediaItems$2", m489f = "MediaRepository.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class MediaRepository$fetchMediaItems$2 extends C0NU implements Function2 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Function1 $listUpdatedAction;
    public final /* synthetic */ int $pageNumber;
    public final /* synthetic */ int $pageSize;
    public final /* synthetic */ boolean $shouldFilterFaces;
    public int label;
    public final /* synthetic */ C41004Jab this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaRepository$fetchMediaItems$2(Context context, C41004Jab c41004Jab, InterfaceC09350Kg interfaceC09350Kg, Function1 function1, int i, int i2, boolean z) {
        super(2, interfaceC09350Kg);
        this.$context = context;
        this.$pageSize = i;
        this.$pageNumber = i2;
        this.$listUpdatedAction = function1;
        this.$shouldFilterFaces = z;
        this.this$0 = c41004Jab;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Context context = this.$context;
        int i = this.$pageSize;
        int i2 = this.$pageNumber;
        return new MediaRepository$fetchMediaItems$2(context, this.this$0, interfaceC09350Kg, this.$listUpdatedAction, i, i2, this.$shouldFilterFaces);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MediaRepository$fetchMediaItems$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ContentResolver contentResolver = this.$context.getContentResolver();
        C24750yX.A0C(contentResolver);
        C24750yX.A0F(uri);
        int i = this.$pageSize;
        int i2 = this.$pageNumber;
        String[] strArr = {"_id", Property.ICON_TEXT_FIT_WIDTH, Property.ICON_TEXT_FIT_HEIGHT, "date_added"};
        int i3 = i2 * i;
        String[] strArr2 = {String.valueOf(i3)};
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString(AbstractC93724aA.A00(296), "_id >= ?");
        bundleA0G.putStringArray(AbstractC93724aA.A00(297), strArr2);
        bundleA0G.putString("android:query-arg-sql-sort-order", "_id DESC");
        bundleA0G.putInt(AbstractC93724aA.A00(295), i);
        bundleA0G.putInt("android:query-arg-offset", i3);
        C09K.A00(C0RG.A01, uri != null ? uri.getAuthority() : null, 1808411623);
        Cursor cursorQuery = contentResolver.query(uri, strArr, bundleA0G, null);
        if (cursorQuery != null) {
            boolean z = this.$shouldFilterFaces;
            Context context = this.$context;
            int i4 = this.$pageSize;
            try {
                int columnIndex = cursorQuery.getColumnIndex("_id");
                while (cursorQuery.moveToNext()) {
                    Uri uriWithAppendedId = ContentUris.withAppendedId(uri, cursorQuery.getInt(columnIndex));
                    C24750yX.A0C(uriWithAppendedId);
                    if (z) {
                        ContentResolver contentResolver2 = context.getContentResolver();
                        C24750yX.A0C(contentResolver2);
                        if (C41004Jab.A00(contentResolver2, uriWithAppendedId)) {
                        }
                    }
                    C37635HuA c37635HuA = new C37635HuA();
                    c37635HuA.A00 = uriWithAppendedId;
                    c37635HuA.A01 = null;
                    c37635HuA.A04 = false;
                    c37635HuA.A03 = false;
                    c37635HuA.A02 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(c37635HuA);
                }
                if (cursorQuery.getCount() % i4 == 0) {
                    z = cursorQuery.getCount() != 0;
                    cursorQuery.close();
                } else {
                    cursorQuery.close();
                }
            } finally {
            }
        }
        if (z) {
            arrayListA0t.add(C37636HuB.A00);
        }
        this.$listUpdatedAction.invoke(arrayListA0t);
        return C0Es.A00;
    }
}
