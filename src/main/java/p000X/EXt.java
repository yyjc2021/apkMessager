package p000X;

import com.facebook.common.stringformat.StringFormatUtil;

/* loaded from: classes7.dex */
public final class EXt extends GDA {
    public EXt() {
        String str = C33651cP.A1C;
        String strA0Z = AbstractC10760Rg.A0Z(str, StringFormatUtil.formatStrLocaleSafe("composer/?%s=<share_link>&%s=<app_id>&%s=true&%s=<in_app>&%s=null&%s=null&%s=null&%s=null&%s=null&%s=<next>&%s=<host_url>", "link", "app_id", "is_web_share", "is_in_app_web_share", "name", "caption", "description", "picture", "quote", "next", "host_url"));
        C1BN.A0B();
        A00("dialog/share_open_graph?href={share_link}&app_id={#app_id 0}&in_app={in_app false}&next={next null}&host_url={host_url null}", strA0Z);
        A00("sharer?u={share_link}&app_id={#app_id 0}&in_app={in_app false}&next={next null}&host_url={host_url null}", strA0Z);
        A00("sharer.php?u={share_link}&app_id={#app_id 0}&in_app={in_app false}&next={next null}&host_url={host_url null}", strA0Z);
        A00("sharer/sharer.php?u={share_link}&app_id={#app_id 0}&in_app={in_app false}&next={next null}&host_url={host_url null}", strA0Z);
        A00("sharer/sharer.php?p[url]={share_link}&p[app_id]={#app_id 0}&in_app={in_app false}&next={next null}&host_url={host_url null}", strA0Z);
        A00("dialog/share?href={share_link}&app_id={#app_id 0}&in_app={in_app false}&quote={quote null}&next={next null}&host_url={host_url null}", AbstractC10760Rg.A0Z(str, StringFormatUtil.formatStrLocaleSafe("composer/?%s=<share_link>&%s=<app_id>&%s=true&%s=<in_app>&%s=null&%s=null&%s=null&%s=null&%s=<quote>&%s=<next>&%s=<host_url>", "link", "app_id", "is_web_share", "is_in_app_web_share", "name", "caption", "description", "picture", "quote", "next", "host_url")));
        A00("dialog/feed?link={share_link}&app_id={#app_id 0}&name={name null}&caption={caption null}&description={description null}&picture={picture null}&in_app={in_app false}&next={next null}&host_url={host_url null}", AbstractC10760Rg.A0Z(str, StringFormatUtil.formatStrLocaleSafe("composer/?%s=<share_link>&%s=<app_id>&%s=<name>&%s=<caption>&%s=<description>&%s=<picture>&%s=null&%s=true&%s=<in_app>&%s=<next>&%s=<host_url>", "link", "app_id", "name", "caption", "description", "picture", "quote", "is_web_share", "is_in_app_web_share", "next", "host_url")));
    }

    private void A00(String str, String str2) {
        A03(AbstractC10760Rg.A0Z(AbstractC93724aA.A00(86), str), str2);
        A03(AbstractC10760Rg.A0Z("https://m.facebook.com/", str), str2);
        A03(AbstractC10760Rg.A0Z("https://facebook.com/", str), str2);
        A03(AbstractC10760Rg.A0Z("http://www.facebook.com/", str), str2);
        A03(AbstractC10760Rg.A0Z("http://m.facebook.com/", str), str2);
        A03(AbstractC10760Rg.A0Z("http://facebook.com/", str), str2);
    }
}
