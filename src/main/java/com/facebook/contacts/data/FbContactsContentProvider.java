package com.facebook.contacts.data;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.facebook.secure.content.delegate.SameKeyContentProviderDelegate;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p000X.AbstractC10760Rg;
import p000X.AbstractC272018e;
import p000X.AbstractC29281Ij;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C0M4;
import p000X.C0Z3;
import p000X.C18800mq;
import p000X.C18810mr;
import p000X.C18820ms;
import p000X.C18830mt;
import p000X.C19p;
import p000X.C1C7;
import p000X.C26m;
import p000X.C272118f;
import p000X.C4GG;
import p000X.GCQ;
import p000X.InterfaceC883949w;

/* loaded from: classes.dex */
public class FbContactsContentProvider extends C0Z3 {

    public class Impl extends SameKeyContentProviderDelegate {
        public C18800mq A00;
        public C18810mr A01;
        public C18820ms A02;
        public C18830mt A03;
        public GCQ A04;
        public final C0M4 A05;
        public final C0M4 A06;
        public final C0M4 A07;
        public final C0M4 A08;
        public volatile ImmutableMap A09;
        public volatile ImmutableMap A0A;
        public volatile ImmutableMap A0B;

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public synchronized void A0b() {
            C02M.A05("ContactsContentProvider.onInitialize", -1635731484);
            try {
                this.A00 = new C18800mq(this);
                this.A03 = new C18830mt(this);
                this.A02 = new C18820ms(this);
                this.A01 = new C18810mr(this);
                GCQ gcq = new GCQ();
                this.A04 = gcq;
                C0M4 c0m4 = this.A07;
                gcq.A01(this.A00, ((C26m) c0m4.get()).A08, "contacts_with_fbids");
                this.A04.A01(this.A03, ((C26m) c0m4.get()).A08, "sms_favorites");
                this.A04.A01(this.A02, ((C26m) c0m4.get()).A08, "search");
                this.A04.A01(this.A02, ((C26m) c0m4.get()).A08, "search/");
                this.A04.A01(this.A02, ((C26m) c0m4.get()).A08, "search/*");
                this.A04.A01(this.A02, ((C26m) c0m4.get()).A08, "search/*/*");
                this.A04.A01(this.A01, ((C26m) c0m4.get()).A08, "contact_index");
                C02M.A00(-463834669);
            } catch (Throwable th) {
                C02M.A00(2039584634);
                throw th;
            }
        }

        public ImmutableMap A01() {
            if (this.A09 == null) {
                ImmutableMap.Builder builder = ImmutableMap.builder();
                builder.put("_id", "_id");
                builder.put("fbid", "fbid");
                builder.put("type", "type");
                builder.put("link_type", "link_type");
                builder.put("communication_rank", "communication_rank");
                builder.put("with_tagging_rank", "with_tagging_rank");
                builder.put("is_messenger_user", "is_messenger_user");
                builder.put("is_on_viewer_contact_list", "is_on_viewer_contact_list");
                builder.put("contact_relationship_status", "contact_relationship_status");
                builder.put("viewer_connection_status", "viewer_connection_status");
                builder.put("viewer_ig_follow_status", "viewer_ig_follow_status");
                builder.put("add_source", "add_source");
                builder.put("is_broadcast_recipient_holdout", "is_broadcast_recipient_holdout");
                builder.put("sort_name_key", "sort_name_key");
                builder.put("phonebook_section_key", "phonebook_section_key");
                builder.put("data", "data");
                builder.put("first_name", "first_name");
                builder.put("last_name", "last_name");
                builder.put("display_name", "display_name");
                builder.put("small_picture_url", "small_picture_url");
                builder.put("big_picture_url", "big_picture_url");
                builder.put("huge_picture_url", "huge_picture_url");
                builder.put("small_picture_size", "small_picture_size");
                builder.put("big_picture_size", "big_picture_size");
                builder.put("huge_picture_size", "huge_picture_size");
                builder.put("is_mobile_pushable", "is_mobile_pushable");
                builder.put("messenger_install_time_ms", "messenger_install_time_ms");
                builder.put("added_time_ms", "added_time_ms");
                builder.put("last_fetch_time_ms", "last_fetch_time_ms");
                builder.put("is_indexed", "is_indexed");
                builder.put("bday_month", "bday_month");
                builder.put("bday_day", "bday_day");
                builder.put("is_partial", "is_partial");
                builder.put("messenger_invite_priority", "messenger_invite_priority");
                builder.put("is_memorialized", "is_memorialized");
                builder.put("is_aloha_proxy_confirmed", "is_aloha_proxy_confirmed");
                builder.put("aloha_proxy_user_owners", "aloha_proxy_user_owners");
                builder.put("is_message_ignored_by_viewer", "is_message_ignored_by_viewer");
                builder.put("favorite_color", "favorite_color");
                builder.put("is_viewer_managing_parent", "is_viewer_managing_parent");
                builder.put("work_info", "work_info");
                builder.put("is_managing_parent_approved_user", "is_managing_parent_approved_user");
                builder.put("nickname_for_viewer", "nickname_for_viewer");
                builder.put("restriction_type", "restriction_type");
                builder.put("mentions_messenger_sharing_score", "mentions_messenger_sharing_score");
                builder.put("avatar_id", "avatar_id");
                builder.put("is_avatar_public_and_usable_by_viewer", "is_avatar_public_and_usable_by_viewer");
                builder.put("avatar_preview_uri", "avatar_preview_uri");
                this.A09 = builder.build();
            }
            return this.A09;
        }

        public ImmutableMap A02() {
            if (this.A0A == null) {
                ImmutableMap.Builder builder = ImmutableMap.builder();
                builder.put("PHONE_LOCAL", "phone_local");
                builder.put("PHONE_NATIONAL", "phone_national");
                builder.put("PHONE_E164", "phone_e164");
                builder.put("PHONE_VERIFIED", "phone_verified");
                this.A0A = builder.build();
            }
            return this.A0A;
        }

        public ImmutableMap A03() {
            if (this.A0B == null) {
                ImmutableMap.Builder builder = ImmutableMap.builder();
                builder.put("raw_phone_number", "raw_phone_number");
                builder.put("display_order", "display_order");
                this.A0B = builder.build();
            }
            return this.A0B;
        }

        public static String A07(Impl impl, String str) {
            if (str == null) {
                str = "";
            }
            C4GG it = impl.A01().keySet().iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                if (str.contains(strA0h)) {
                    return strA0h;
                }
            }
            return null;
        }

        public static String A08(String str, String str2) {
            return (str == null || str2 == null || "_id".equals(str2)) ? AbstractC29281Ij.A0A(str) ? "is_indexed = 1" : AbstractC10760Rg.A0Z(str, " AND is_indexed = 1") : str;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x000b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private String A09(String str, String str2, StringBuilder sb) {
            boolean z;
            StringBuilder sbA0n;
            String str3;
            if (str != null) {
                z = InterfaceC883949w.A01.contains(str);
            }
            Preconditions.checkState(z);
            if (str == null || "_id".equals(str)) {
                sbA0n = AnonymousClass001.A0n(str2);
                str3 = " AS c ";
            } else {
                String str4 = (String) A01().get(str);
                sb.append(", idx.indexed_data AS ");
                sb.append(str4);
                sbA0n = AnonymousClass001.A0n(str2);
                sbA0n.append(" AS c INNER JOIN contacts_indexed_data AS idx ON (c.internal_id = idx.contact_internal_id AND idx.type = '");
                sbA0n.append(str4);
                str3 = "') ";
            }
            return AnonymousClass001.A0e(str3, sbA0n);
        }

        public static void A0A(StringBuilder sb, String str) {
            if ("_id".equals(str)) {
                return;
            }
            if (!"data".equals(str) && !"is_indexed".equals(str) && !InterfaceC883949w.A00.contains(str)) {
                throw AbstractC10760Rg.A04("Unknown field: ", str);
            }
            sb.append(", c.");
            sb.append(str);
            sb.append(" AS ");
            sb.append(str);
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public Cursor A0X(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
            C02M.A05("FbContactsContentProvider.doQuery", -646294489);
            try {
                Cursor cursorA03 = this.A04.A00(uri).A03(uri, strArr, str, strArr2, str2);
                C02M.A02(2111945730);
                return cursorA03;
            } catch (Throwable th) {
                C02M.A02(-1198524998);
                throw th;
            }
        }

        public String A0h(String str, String str2, String str3, String[] strArr) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Collections.addAll(linkedHashSet, strArr);
            if (str2 == null) {
                str2 = "";
            }
            C4GG it = A01().keySet().iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                if (str2.contains(strA0h)) {
                    linkedHashSet.add(strA0h);
                }
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("c.internal_id AS _id");
            String strA09 = A09(str3, str, sbA0k);
            if (str3 != null) {
                linkedHashSet.remove(str3);
            }
            Iterator it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                A0A(sbA0k, AnonymousClass001.A0h(it2));
            }
            StringBuilder sbA0o = AnonymousClass001.A0o("(SELECT ");
            sbA0o.append((CharSequence) sbA0k);
            sbA0o.append(" FROM ");
            sbA0o.append(strA09);
            return AnonymousClass001.A0e(")", sbA0o);
        }

        public Impl(C0Z3 c0z3) {
            super(c0z3);
            this.A08 = AbstractC272018e.A02(66401);
            this.A07 = C272118f.A00(16745);
            this.A05 = AbstractC272018e.A02(66737);
            this.A06 = C1C7.A00(((C19p) C272118f.A01(66011)).A02());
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
        public Uri A0Y(Uri uri, ContentValues contentValues) {
            throw AnonymousClass001.A0p();
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public String A0a(Uri uri) {
            throw AnonymousClass001.A0p();
        }
    }
}
