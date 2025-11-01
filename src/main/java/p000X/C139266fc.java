package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.stickers.model.AvatarStickerMetadata;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.model.StickerSuggestionsRuleModel;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* renamed from: X.6fc */
/* loaded from: classes4.dex */
public final class C139266fc {
    public StickerSuggestionsRuleModel A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public ImmutableList A04;
    public String A05;
    public final C183548kP A06;
    public final C139276fd A07;
    public final Map A08;
    public final FbUserSession A09;
    public final C183548kP A0A;
    public final InterfaceC17960lN A0B;
    public final C0M4 A0C;
    public final FbSharedPreferences A0D;
    public final Map A0E;

    /* JADX WARN: Type inference failed for: r3v0, types: [X.6fe] */
    public C139266fc(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A09 = fbUserSession;
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C5v8 c5v8 = (C5v8) C272118f.A01(67672);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        C62Z c62z = (C62Z) C272118f.A01(66610);
        C139276fd c139276fd = (C139276fd) AbstractC272018e.A05(69266);
        final int iA00 = c5v8.A00(30720, 102400);
        final ?? r3 = new Object() { // from class: X.6fe
        };
        C2EZ c2ez = c62z.A00;
        final C48992Ea c48992EaA00 = c2ez.A00("stickers");
        C183548kP c183548kP = new C183548kP(c48992EaA00, iA00) { // from class: X.6ff
            @Override // p000X.C183548kP
            public int A04(Object obj, Object obj2) {
                int length;
                int length2;
                String path;
                String path2;
                String path3;
                String path4;
                String path5;
                String path6;
                String path7;
                String path8;
                String strName;
                String strName2;
                String str = (String) obj;
                Sticker sticker = (Sticker) obj2;
                C24750yX.A0G(str, 0);
                int length3 = str.length();
                if (sticker != null) {
                    int length4 = sticker.A0D.length() + sticker.A0F.length();
                    String str2 = sticker.A0E;
                    int length5 = length4 + (str2 != null ? str2.length() : 0);
                    AvatarStickerMetadata avatarStickerMetadata = sticker.A0B;
                    if (avatarStickerMetadata != null) {
                        String str3 = avatarStickerMetadata.A02;
                        int length6 = str3 != null ? str3.length() : 0;
                        String str4 = avatarStickerMetadata.A03;
                        int length7 = length6 + (str4 != null ? str4.length() : 0) + 4 + 1;
                        String str5 = avatarStickerMetadata.A01;
                        length2 = length7 + (str5 != null ? str5.length() : 0);
                    } else {
                        length2 = 0;
                    }
                    int i = length5 + length2;
                    EnumC39979Iy0 enumC39979Iy0 = sticker.A09;
                    int length8 = i + ((enumC39979Iy0 == null || (strName2 = enumC39979Iy0.name()) == null) ? 0 : strName2.length());
                    EnumC143496nE enumC143496nE = sticker.A0A;
                    int length9 = length8 + ((enumC143496nE == null || (strName = enumC143496nE.name()) == null) ? 0 : strName.length());
                    String path9 = sticker.A08.getPath();
                    int length10 = length9 + (path9 != null ? path9.length() : 0);
                    Uri uri = sticker.A07;
                    int length11 = length10 + ((uri == null || (path8 = uri.getPath()) == null) ? 0 : path8.length());
                    Uri uri2 = sticker.A01;
                    int length12 = length11 + ((uri2 == null || (path7 = uri2.getPath()) == null) ? 0 : path7.length());
                    Uri uri3 = sticker.A00;
                    int length13 = length12 + ((uri3 == null || (path6 = uri3.getPath()) == null) ? 0 : path6.length());
                    Uri uri4 = sticker.A06;
                    int length14 = length13 + ((uri4 == null || (path5 = uri4.getPath()) == null) ? 0 : path5.length());
                    Uri uri5 = sticker.A05;
                    int length15 = length14 + ((uri5 == null || (path4 = uri5.getPath()) == null) ? 0 : path4.length());
                    Uri uri6 = sticker.A03;
                    int length16 = length15 + ((uri6 == null || (path3 = uri6.getPath()) == null) ? 0 : path3.length());
                    Uri uri7 = sticker.A02;
                    int length17 = length16 + ((uri7 == null || (path2 = uri7.getPath()) == null) ? 0 : path2.length());
                    Uri uri8 = sticker.A04;
                    int length18 = length17 + ((uri8 == null || (path = uri8.getPath()) == null) ? 0 : path.length()) + 28;
                    String str6 = sticker.A0G;
                    length = length18 + (str6 != null ? str6.length() : 0);
                } else {
                    length = 0;
                }
                return length3 + length;
            }
        };
        c62z.A01.CmS(c183548kP);
        this.A0A = c183548kP;
        this.A06 = new C183548kP(c2ez.A00("search_stickers"), 50, Integer.MAX_VALUE);
        this.A0B = interfaceC17960lN;
        this.A0D = fbSharedPreferences;
        this.A0E = new HashMap();
        this.A08 = new HashMap();
        this.A04 = null;
        this.A02 = null;
        this.A01 = null;
        this.A05 = "";
        this.A00 = null;
        this.A07 = c139276fd;
        this.A0C = AbstractC29061Hl.A02(fbUserSession, 115602);
    }

    public static final ImmutableList A00(C139266fc c139266fc, Collection collection) {
        ImmutableList immutableListBuild;
        if (collection == null) {
            immutableListBuild = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                Object obj = c139266fc.A0E.get(it.next());
                if (obj != null) {
                    builder.add(obj);
                }
            }
            immutableListBuild = builder.build();
        }
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    public final synchronized TriState A01(String str) {
        TriState triState;
        C24750yX.A0G(str, 0);
        EnumC142416lP enumC142416lP = EnumC142416lP.A03;
        if (A0E(enumC142416lP)) {
            LinkedHashSet linkedHashSet = (LinkedHashSet) this.A08.get(enumC142416lP);
            triState = (linkedHashSet == null || !linkedHashSet.contains(str)) ? TriState.NO : TriState.YES;
        } else {
            triState = TriState.UNSET;
        }
        return triState;
    }

    public final synchronized Sticker A02(String str) {
        return (Sticker) this.A0A.A05(str);
    }

    public final synchronized StickerPack A03(String str) {
        C24750yX.A0G(str, 0);
        Map map = this.A0E;
        if (!map.containsKey(str)) {
            return null;
        }
        return (StickerPack) map.get(str);
    }

    public final synchronized ImmutableList A04(EnumC147146tj enumC147146tj, EnumC142416lP enumC142416lP) {
        ImmutableList immutableListBuild;
        ImmutableList immutableListA00 = A00(this, (Collection) this.A08.get(enumC142416lP));
        if (immutableListA00.isEmpty()) {
            immutableListBuild = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            Iterator<E> it = immutableListA00.iterator();
            while (it.hasNext()) {
                StickerPack stickerPack = (StickerPack) it.next();
                if (stickerPack.A06.A01(enumC147146tj)) {
                    builderA0x.add((Object) stickerPack);
                }
            }
            immutableListBuild = builderA0x.build();
        }
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    public final synchronized ImmutableList A05(Collection collection) {
        ImmutableList immutableListBuild;
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Sticker stickerA02 = A02((String) it.next());
            if (stickerA02 != null) {
                builder.add((Object) stickerA02);
            }
        }
        immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized ImmutableList A06(boolean z, boolean z2) {
        ImmutableList immutableList;
        boolean z3;
        boolean z4;
        C143486nD c143486nD = (C143486nD) this.A0C.get();
        synchronized (c143486nD) {
            immutableList = c143486nD.A00;
        }
        ImmutableList immutableList2 = this.A02;
        if (immutableList2 == null || !((immutableList != null && !immutableList.isEmpty()) || z || z2)) {
            return immutableList2;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableList2);
        while (c4ggA0e.hasNext()) {
            Sticker sticker = (Sticker) c4ggA0e.next();
            boolean z5 = true;
            if (immutableList != null) {
                z3 = immutableList.contains(sticker.A0D);
            }
            if (z) {
                z4 = sticker.A0A == EnumC143496nE.PAIR_AI_GENERATED;
            }
            if (!z2 || sticker.A0A != EnumC143496nE.CUSTOM) {
                z5 = false;
            }
            if (!z3 && !z4 && !z5) {
                builder.add((Object) sticker);
            }
        }
        return builder.build();
    }

    public final synchronized void A07() {
        C183548kP.A03(this.A0A, -1);
        this.A0E.clear();
        this.A08.clear();
        C183548kP.A03(this.A06, -1);
        this.A04 = null;
        this.A01 = null;
        this.A02 = null;
        this.A05 = "";
        this.A00 = null;
        AbstractC93754aD.A1A(this.A0B, this.A0D.edit(), AbstractC106674zi.A0F);
    }

    public final synchronized void A08(StickerPack stickerPack) {
        C24750yX.A0G(stickerPack, 0);
        String str = stickerPack.A0B;
        if (A0F(str)) {
            this.A0E.put(str, stickerPack);
        }
    }

    public final synchronized void A09(StickerPack stickerPack, EnumC142416lP enumC142416lP) {
        C24750yX.A0G(stickerPack, 1);
        Map map = this.A08;
        LinkedHashSet linkedHashSet = (LinkedHashSet) map.get(enumC142416lP);
        if (linkedHashSet == null) {
            throw AnonymousClass001.A0P("Tried to add a StickerPack before it was set");
        }
        Map map2 = this.A0E;
        String str = stickerPack.A0B;
        map2.put(str, stickerPack);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(str);
        arrayListA0t.addAll(linkedHashSet);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.addAll(arrayListA0t);
        map.put(enumC142416lP, linkedHashSet2);
    }

    public final synchronized void A0A(EnumC142416lP enumC142416lP, List list) {
        C24750yX.A0I(enumC142416lP, list);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            StickerPack stickerPack = (StickerPack) it.next();
            Map map = this.A0E;
            String str = stickerPack.A0B;
            map.put(str, stickerPack);
            linkedHashSet.add(str);
        }
        this.A08.put(enumC142416lP, linkedHashSet);
    }

    public final synchronized void A0B(Collection collection) {
        C24750yX.A0G(collection, 0);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Sticker sticker = (Sticker) it.next();
            this.A0A.A06(sticker.A0D, sticker);
        }
    }

    public final void A0C(List list) {
        C24750yX.A0G(list, 0);
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) list);
        synchronized (this) {
            this.A01 = ImmutableList.copyOf((Collection) immutableListCopyOf);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x001e A[Catch: all -> 0x0068, TryCatch #0 {, blocks: (B:45:0x000c, B:46:0x0010, B:47:0x0018, B:49:0x001e, B:51:0x0034, B:53:0x003c, B:55:0x0044, B:57:0x004c, B:59:0x0054, B:61:0x005c, B:62:0x0060), top: B:68:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0D(List list) {
        C4GG c4ggA0e;
        C24750yX.A0G(list, 0);
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) list);
        synchronized (this) {
            if (immutableListCopyOf == null) {
                immutableListCopyOf = ImmutableList.m410of();
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                c4ggA0e = C18N.A0e(immutableListCopyOf);
                while (c4ggA0e.hasNext()) {
                    Sticker sticker = (Sticker) c4ggA0e.next();
                    C139276fd c139276fd = this.A07;
                    C24750yX.A0F(sticker);
                    C24750yX.A0G(sticker, 0);
                    if (C139276fd.A01(sticker.A05) || C139276fd.A01(sticker.A07) || C139276fd.A01(sticker.A00) || !c139276fd.A0B(sticker.A01) || !c139276fd.A0B(sticker.A08) || !c139276fd.A0B(sticker.A06)) {
                        builderA0x.add((Object) sticker);
                    }
                }
                this.A02 = builderA0x.build();
            } else {
                ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                c4ggA0e = C18N.A0e(immutableListCopyOf);
                while (c4ggA0e.hasNext()) {
                }
                this.A02 = builderA0x2.build();
            }
        }
    }

    public final synchronized boolean A0E(EnumC142416lP enumC142416lP) {
        C24750yX.A0G(enumC142416lP, 0);
        return AnonymousClass001.A1S(this.A08.get(enumC142416lP));
    }

    public final synchronized boolean A0F(String str) {
        C24750yX.A0G(str, 0);
        return this.A0E.containsKey(str);
    }
}
