package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.audience.model.interfaces.DirectShareAudience;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.ipc.composer.model.ComposerPageTargetData;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class PendingStoryShortcutAudience implements Parcelable {
    public static volatile DirectShareAudience A04;
    public static final Parcelable.Creator CREATOR = new C54145QqH(4);
    public DirectShareAudience A00;
    public ViewerContext A01;
    public ComposerPageTargetData A02;
    public Set A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:58:0x0066 A[Catch: Exception -> 0x0070, TRY_LEAVE, TryCatch #0 {Exception -> 0x0070, blocks: (B:37:0x0007, B:39:0x000f, B:52:0x0049, B:54:0x0051, B:58:0x0066, B:46:0x0027, B:48:0x002f, B:49:0x0038, B:51:0x0040, B:55:0x005d), top: B:64:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            DirectShareAudience directShareAudience = null;
            ComposerPageTargetData composerPageTargetData = null;
            ViewerContext viewerContext = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -1657104334) {
                            if (iA03 != 883394394) {
                                if (iA03 == 975628804 && strA1q.equals("audience")) {
                                    directShareAudience = (DirectShareAudience) AbstractC39481nm.A03(abstractC78133k5, c4mv, DirectShareAudience.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(directShareAudience, "audience", hashSetA0x);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals("page_data")) {
                                composerPageTargetData = (ComposerPageTargetData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerPageTargetData.class);
                            }
                        } else if (strA1q.equals("page_viewer_context")) {
                            viewerContext = (ViewerContext) AbstractC39481nm.A03(abstractC78133k5, c4mv, ViewerContext.class);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, PendingStoryShortcutAudience.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new PendingStoryShortcutAudience(directShareAudience, viewerContext, composerPageTargetData, hashSetA0x);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            PendingStoryShortcutAudience pendingStoryShortcutAudience = (PendingStoryShortcutAudience) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, pendingStoryShortcutAudience.A00(), "audience");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, pendingStoryShortcutAudience.A02, "page_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, pendingStoryShortcutAudience.A01, "page_viewer_context");
            c4mk.A0j();
        }
    }

    public PendingStoryShortcutAudience(DirectShareAudience directShareAudience, ViewerContext viewerContext, ComposerPageTargetData composerPageTargetData, Set set) {
        this.A00 = directShareAudience;
        this.A02 = composerPageTargetData;
        this.A01 = viewerContext;
        this.A03 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public DirectShareAudience A00() {
        if (this.A03.contains("audience")) {
            return this.A00;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = new DirectShareAudience(null, null, null, null, "", false);
                }
            }
        }
        return A04;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PendingStoryShortcutAudience) {
                PendingStoryShortcutAudience pendingStoryShortcutAudience = (PendingStoryShortcutAudience) obj;
                if (!C24750yX.areEqual(A00(), pendingStoryShortcutAudience.A00()) || !C24750yX.areEqual(this.A02, pendingStoryShortcutAudience.A02) || !C24750yX.areEqual(this.A01, pendingStoryShortcutAudience.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A02, C2N6.A03(A00())));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        DirectShareAudience directShareAudience = this.A00;
        if (directShareAudience == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            directShareAudience.writeToParcel(parcel, i);
        }
        ComposerPageTargetData composerPageTargetData = this.A02;
        if (composerPageTargetData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerPageTargetData.writeToParcel(parcel, i);
        }
        ViewerContext viewerContext = this.A01;
        if (viewerContext == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            viewerContext.writeToParcel(parcel, i);
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
